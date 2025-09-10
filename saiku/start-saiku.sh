#!/bin/sh

DIR_REL=$1
#echo $DIR_REL

TEMP="${DIR_REL%\"}"
TEMP="${TEMP#\"}"

DIR_REL=$TEMP

if [ -z "$DIR_REL" ]
then
DIR_REL=`dirname $0`
fi

echo $DIR_REL

cd $DIR_REL
DIR=`pwd`
cd -

. "$DIR/set-java.sh"

 setJava

 cd "$DIR/tomcat/bin"
 export CATALINA_OPTS="-server -Xms50G -Xmx60G -XX:+UseG1GC -XX:GCPauseIntervalMillis=300 -XX:MaxGCPauseMillis=200 -XX:ParallelGCThreads=20 -XX:ConcGCThreads=5 -XX:InitiatingHeapOccupancyPercent=0 -XX:G1ReservePercent=10 -XX:ParallelGCThreads=32 -XX:ConcGCThreads=32 -XX:+UseStringDeduplication -XX:+UseLargePages -XX:+AggressiveOpts -Dfile.encoding=UTF-8 -Dorg.apache.tomcat.util.buf.UDecoder.ALLOW_ENCODED_SLASH=true -Djava.awt.headless=true -Dcom.sun.management.jmxremote -Dcom.sun.management.jmxremote.port=10052 -Dcom.sun.management.jmxremote.authenticate=false -Dcom.sun.management.jmxremote.ssl=false"
 JAVA_HOME=$_JAVA_HOME
 sh startup.sh
