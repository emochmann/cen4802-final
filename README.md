# cen4802
# Java To-Do List Web Application

**Author: Emily Ochmann**


This project is a Java web application that allows users to manage a simple to-do list. Users can 
view, add, and delete tasks, as well as mark tasks as completed. The application uses Java, Hibernate, 
Maven, and Tomcat and can be accessed through a web browser.

This application is based on a To-Do List project that I originally created for a previous course 
assignment. I reused and modified the project for CEN4802 to practice version control and DevOps 
concepts using Git and GitHub.

# Unit Testing

JUnit 5 is used to run automated unit tests for this project. The tests check different behaviors of the Task class, including the task description and completed status.

The unit tests can be run with:

mvn test

The full project can be built and tested with:

mvn clean package


Assignment 6 - Application Deployment

For this assignment, I used Kubernetes in Docker Desktop to deploy my Java To-Do List application. I used the same Docker image from Assignment 5.

Deployment Setup

I created two files to set up my application in Kubernetes:

deployment.yaml - Tells Kubernetes which Docker image to use and runs one instance of my application on port 8080.

service.yaml - Allows Kubernetes to connect to my application.

Deploying the Application

I used these commands to deploy my application:

kubectl apply -f deployment.yaml
kubectl apply -f service.yaml

I checked that everything was running with:

kubectl get deployments
kubectl get pods
kubectl get services

Testing the Application

I used port forwarding to open my application in my browser:

kubectl port-forward service/mod6todo-service 8082:8080

I opened http://localhost:8082/todo and confirmed that my To-Do List application loaded and displayed my tasks.

Managing the Deployment

I tested scaling by increasing my application from one instance to two:

kubectl scale deployment mod6todo-deployment --replicas=2

I checked the pods afterward and confirmed that both were running.

Cleaning Up

After testing, I removed my deployment and Service:

kubectl delete -f deployment.yaml
kubectl delete -f service.yaml

I checked again to make sure the application was no longer running.

Troubleshooting

At first, my application wouldn't start because Kubernetes couldn't find my Docker image. I checked the error, loaded my existing image into Kubernetes, and restarted the deployment. After that, my application ran successfully.