from fastapi import FastAPI

app = FastAPI()

@app.get("/hello")
async def hello():
    return {"message": "Hello world"}





from fastapi import FastAPI

app = FastAPI()

@app.get("/welcome")
async def welcome(name: str):
    return {"message": f"Welcome {name}"}


from fastapi import FastAPI, status
from pydantic import BaseModel
from typing import List

app = FastAPI()

class Student(BaseModel):
    Reference: str
    FirstName: str
    LastName: str
    Age: int

students_db = []

@app.post("/students", status_code=status.HTTP_201_CREATED)
async def create_students(new_students: List[Student]):
    students_db.extend(new_students)
    return students_db


@app.get("/students")
async def get_students():
    return students_db


@app.put("/students")
async def update_student(student: Student):
    for i, s in enumerate(students_db):
        if s.Reference == student.Reference:
            students_db[i] = student
            return {"message": "Student updated"}
    students_db.append(student)
    return {"message": "Student added"}


from fastapi import Header, HTTPException

@app.get("/students-authorized")
async def get_students_authorized(Authorization: str = Header(None)):
    if Authorization is None:
        raise HTTPException(status_code=401, detail="Unauthorized")
    if Authorization != "bon courage":
        raise HTTPException(status_code=403, detail="Forbidden")
    return students_db

pip install fastapi uvicorn pydantic

uvicorn main:app --reload
