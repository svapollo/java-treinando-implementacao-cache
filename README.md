# Demo Cache com Redis

Projeto Spring Boot para treinar a implementação de cache com Redis.
Baseado num projeto implementado em curso da DIO + melhorias como usar DELETE ao invés de GET para limpar o cache, etc.

## Como rodar localmente

Suba o Redis:

```bash
docker compose -f docker/docker-compose.yml up -d
```

Em seguida, rode a aplicação:

```bash
./mvnw spring-boot:run
```

## Testando o cache

- Busque os produtos:
```bash
curl http://localhost:8081/products/
```

- Limpar o cache:
```bash
curl -X DELETE http://localhost:8081/admin/cache/products
```

### Acompanhar cache no Redis

```bash
docker exec -it redis redis-cli
```

- Listar chaves:
```bash
KEYS *
```
- Remover chaves:
```bash
DEL "product-cache::SimpleKey []"
```