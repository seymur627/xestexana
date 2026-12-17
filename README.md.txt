Salam bu menim lahiyemdi Xestexana burada men Mysql ve spring boot istifade ederek yazmisam
Burada Controller Service Repository Dto qatlari movcuddur lahiyenin esas meqsedi Department 
ve Doctor melumatlarini idare etmekdir
Numune sorgular:
1. Yeni sobe yaratmaq
POST http://localhost:8080/api/departments
json
{
  "name": "Cerrah",
  "floor": 2
}
2. Butun sobeleri getirmek
GET http://localhost:8080/api/departments

3. Mertebeye gore sobeleri getirmek
GET http://localhost:8080/api/departments/floor?floor=2

4. Yeni hekim yaratmaq
POST http://localhost:8080/api/doctors

{
  "fullName": "Seymur Babayev",
  "specialty": "Cerrah",
  "email": "seymur@gmail.com",
  "experienceYears": 4,
  "departmentId": 1
}

5. Hekim melumatlarini yenilemek
PUT http://localhost:8080/api/doctors/1

{
  "fullName": "Seymur Babayev",
  "specialty": "Cerrah",
  "email": "seymur@gmail.com",
  "experienceYears": 7,
  "departmentId": 1
}

6. Ada gore axtaris
GET http://localhost:8080/api/doctors/search?name=murad

7.Ixtisasa gore axtaris:
GET http://localhost:8080/api/doctors/specialty?specialty=Kardioloq

8.Tecrubeye gore axtaris:
GET http://localhost:8080/api/doctors/experience?years=5

9. En tecrubeli 5 hekim:
GET http://localhost:8080/api/doctors/top5

10. Umumi hekim sayi
GET http://localhost:8080/api/doctors/count