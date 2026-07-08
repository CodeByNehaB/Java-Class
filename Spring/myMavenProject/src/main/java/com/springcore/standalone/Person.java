package com.springcore.standalone;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Person {
    private List<String> friends;
    private Map<String, Integer> feeStr; //key and value pair attribute
    private Properties properties;

    public List<String> getFriends() {
        return friends;
    }

    public void setFriends(List<String> friends) {
        this.friends = friends;
    }

    public Map<String, Integer> getFeeStr() {
        return feeStr;
    }

    public void setFeeStr(Map<String, Integer> feeStr) {
        this.feeStr = feeStr;
    }

    public Properties getProperties() {
        return properties;
    }

    public void setProperties(Properties properties) {
        this.properties = properties;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Person{");
        sb.append("friends=").append(friends);
        sb.append(", feeStr=").append(feeStr);
        sb.append(", properties=").append(properties);
        sb.append('}');
        return sb.toString();
    }
}
