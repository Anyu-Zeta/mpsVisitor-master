#!/bin/bash
# Script de hola mundo
echo "Iniciando aplicativo PackageTracking...."
cd /home/pi/software/springBoot/visitorTracking
java -jar visitorTracking.jar & echo $! > ./visitorTracking.pid.file &

