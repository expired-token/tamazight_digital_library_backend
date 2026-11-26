FROM golang:1.27.1-alpine3.24
WORKDIR /app
COPY go.mod go.sum ./
RUN go mod download
COPY . .
RUN CGO_ENABLED=0 GOOS=linux go build -o /docker-gs-ping
EXPOSE 8080
CMD ["/docker-gs-ping"]


# TODO - Consider improvements for later
# Stage 1: Build the static Go binary
#FROM golang:1.27.1-alpine3.24 AS builder
#WORKDIR /app

# Cache dependencies separately from source code
#COPY go.mod go.sum ./
#RUN --mount=type=cache,target=/go/pkg/mod \
#    go mod download

# Copy source and compile with build cache
#COPY . .
#RUN --mount=type=cache,target=/go/pkg/mod \
#    --mount=type=cache,target=/root/.cache/go-build \
#    CGO_ENABLED=0 GOOS=linux go build -ldflags="-s -w" -o /docker-gs-ping .

# Stage 2: Minimal, non-root runtime image (~2-15 MB)
#FROM gcr.io/distroless/static-debian12:nonroot
#COPY --from=builder /docker-gs-ping /docker-gs-ping

#EXPOSE 8080
#USER nonroot:nonroot
#ENTRYPOINT ["/docker-gs-ping"]

