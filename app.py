import mysql.connector
from flask import Flask, request, render_template, redirect, url_for

app = Flask(__name__)


def get_connection():
    return mysql.connector.connect(
        host="localhost",
        user="root",
        password="root",
        database="student"
    )


@app.route("/")
def dashboard():

    try:
        connection = get_connection()
        cursor = connection.cursor()

        cursor.execute("SELECT COUNT(*) FROM std_info")
        total_students = cursor.fetchone()[0]

        cursor.close()
        connection.close()

        return render_template(
            "dashboard.html",
            total_students=total_students
        )

    except mysql.connector.Error as e:
        return f"Database Error: {e}"


@app.route("/login", methods=["GET", "POST"])
def login():

    if request.method == "POST":

        try:
            connection = get_connection()
            cursor = connection.cursor()

            roll_no = request.form["roll_no"]
            name = request.form["username"]
            PRN = request.form["PRN"]
            phone_no = request.form["phone_no"]
            address = request.form["address"]

            query = """
            INSERT INTO std_info
            (roll_no, name, PRN, phone_no, address)
            VALUES (%s, %s, %s, %s, %s)
            """

            values = (
                roll_no,
                name,
                PRN,
                phone_no,
                address
            )

            cursor.execute(query, values)
            connection.commit()

            print("Student inserted successfully!")

            cursor.close()
            connection.close()

            return redirect(url_for("show_students"))

        except mysql.connector.Error as e:
            return f"Database Error: {e}"

    return render_template("login.html")


@app.route("/students")
def show_students():

    try:
        connection = get_connection()
        cursor = connection.cursor()

        cursor.execute("""
            SELECT roll_no, name, PRN, phone_no, address
            FROM std_info
        """)

        std_info = cursor.fetchall()

        cursor.close()
        connection.close()

        return render_template(
            "students.html",
            std_info=std_info
        )

    except mysql.connector.Error as e:
        return f"Database Error: {e}"


if __name__ == "__main__":
    app.run(debug=True)