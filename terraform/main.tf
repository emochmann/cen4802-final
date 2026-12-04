terraform {
  required_providers {
    docker = {
      source  = "kreuzwerker/docker"
      version = "~> 3.0"
    }
  }
}

provider "docker" {
  host = "unix:///Users/emily/.docker/run/docker.sock"
}

data "docker_image" "mod6todo" {
  name = "mod6todo-iac:1.0"
}

resource "docker_network" "todo_network" {
  name = "mod6todo-iac-network"
}

resource "docker_container" "todo_container" {
  name  = "mod6todo-iac-container"
  image = data.docker_image.mod6todo.id

  ports {
    internal = 8080
    external = 8084
    ip       = "127.0.0.1"
  }

  networks_advanced {
    name = docker_network.todo_network.name
  }
}

output "application_url" {
  value = "http://localhost:8084"
}
