output "application_url" {
  description = "Local application URL when Kubernetes port forwarding is active"
  value       = "http://localhost:8085"
}

output "namespace" {
  description = "Kubernetes namespace"
  value       = kubernetes_namespace_v1.todo.metadata[0].name
}

output "replica_count" {
  description = "Number of configured application replicas"
  value       = var.replica_count
}

output "docker_image" {
  description = "Docker image used for deployment"
  value       = var.image_name
}
