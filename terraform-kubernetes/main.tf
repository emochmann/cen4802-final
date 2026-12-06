terraform {
  required_providers {
    kubernetes = {
      source  = "hashicorp/kubernetes"
      version = "~> 2.0"
    }
  }
}

provider "kubernetes" {
  config_path    = pathexpand("~/.kube/config")
  config_context = "docker-desktop"
}

## Create a namespace for the final project
resource "kubernetes_namespace_v1" "todo" {
  metadata {
    name = "mod6todo-final"
  }
}

## Deploy the To-Do List application
resource "kubernetes_deployment_v1" "todo" {
  metadata {
    name      = "mod6todo-final"
    namespace = kubernetes_namespace_v1.todo.metadata[0].name
  }

  spec {
    replicas = var.replica_count

    selector {
      match_labels = {
        app = "mod6todo-final"
      }
    }

    strategy {
      type = "RollingUpdate"

      rolling_update {
        max_surge       = "1"
        max_unavailable = "0"
      }
    }

    template {
      metadata {
        labels = {
          app = "mod6todo-final"
        }
      }

      spec {
        container {
          name              = "mod6todo"
          image             = var.image_name
          image_pull_policy = "Never"

          port {
            container_port = 8080
          }

          env_from {
            secret_ref {
              name = "mod6todo-db-secret"
            }
          }

          resources {
            requests = {
              cpu    = "100m"
              memory = "256Mi"
            }

            limits = {
              cpu    = "1000m"
              memory = "1Gi"
            }
          }

          readiness_probe {
            http_get {
              path = "/"
              port = 8080
            }

            initial_delay_seconds = 20
            period_seconds        = 10
            timeout_seconds       = 5
          }
        }
      }
    }
  }

  wait_for_rollout = true
}

## Create a service for application traffic
resource "kubernetes_service_v1" "todo" {
  metadata {
    name      = "mod6todo-final-service"
    namespace = kubernetes_namespace_v1.todo.metadata[0].name
  }

  spec {
    selector = {
      app = "mod6todo-final"
    }

    port {
      port        = 8080
      target_port = 8080
      node_port   = 30085
    }

    type = "NodePort"
  }
}