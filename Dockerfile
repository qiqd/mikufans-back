# Dockerfile.linux
FROM ubuntu:20.04

WORKDIR /app

COPY target/mikufans-back target/mikufans-back

RUN chmod +x target/mikufans-back

EXPOSE 56438

CMD ["./target/mikufans-back"]
