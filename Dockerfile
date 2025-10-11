# Use Eclipse Temurin (more secure and maintained alternative)
FROM eclipse-temurin:25-jdk-jammy

# Set metadata
LABEL maintainer="RicAnn"
LABEL description="Rubrica Java Console Application"
LABEL version="1.0"

# Install required packages
RUN apt-get update && apt-get install -y \
    && rm -rf /var/lib/apt/lists/*

# Create non-root user for security
RUN groupadd -r appuser && useradd -r -g appuser appuser

# Set working directory
WORKDIR /app

# Copy source files
COPY --chown=appuser:appuser src/ src/
COPY --chown=appuser:appuser MANIFEST.MF .

# Create directories and set permissions
RUN mkdir -p bin && chown -R appuser:appuser .

# Compile and package application
RUN javac -d bin src/*.java && \
    jar cfm Rubrica.jar MANIFEST.MF -C bin .

# Switch to non-root user
USER appuser

# Create startup script with clear instructions
RUN echo '#!/bin/bash\n\
echo "=== Rubrica - Gestione Contatti ==="\n\
echo "NOTA: Questa applicazione richiede interazione da tastiera"\n\
echo "Assicurati di aver eseguito: docker run -it --rm rubrica:latest"\n\
echo "Avvio applicazione console..."\n\
echo ""\n\
java -jar Rubrica.jar\n\
' > start.sh && chmod +x start.sh

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD java -version || exit 1

# Default command
CMD ["./start.sh"]

# Expose port (for future web interface if needed)
EXPOSE 8080