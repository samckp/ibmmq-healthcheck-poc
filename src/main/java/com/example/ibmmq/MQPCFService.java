package com.example.ibmmq;

import com.ibm.mq.MQQueueManager;
import com.ibm.mq.constants.CMQC;
import com.ibm.mq.pcf.*;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

@Service
public class MQPCFService {

    public String getQMStatus() {
        try {

            Hashtable<String, Object> props = new Hashtable<>();

            props.put(CMQC.HOST_NAME_PROPERTY, "localhost");
            props.put(CMQC.PORT_PROPERTY, 1414);
            props.put(CMQC.CHANNEL_PROPERTY, "DEV.ADMIN.SVRCONN");
            props.put(CMQC.USER_ID_PROPERTY, "admin");
            props.put(CMQC.PASSWORD_PROPERTY, "passw0rd");
            props.put(CMQC.TRANSPORT_PROPERTY, CMQC.TRANSPORT_MQSERIES_CLIENT);

            MQQueueManager qmgr = new MQQueueManager("QM1", props);

            PCFMessageAgent agent = new PCFMessageAgent(qmgr);

            // PCF Command: DISPLAY QMSTATUS
            PCFMessage request = new PCFMessage(CMQCFC.MQCMD_INQUIRE_Q_MGR_STATUS);

            PCFMessage[] responses = agent.send(request);

            StringBuilder result = new StringBuilder();

            for (PCFMessage response : responses) {
                int status = response.getIntParameterValue(CMQCFC.MQIACF_Q_MGR_STATUS);

                result.append("Queue Manager Status Code: ").append(status).append("\n");
            }

            agent.disconnect();
            qmgr.disconnect();

            return result.toString();

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
