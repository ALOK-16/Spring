package org.example.standalonecollection;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class SchoolGroup
{
    private List<String> Friends;
    private Map<String,Integer> FeeStructure;
    private Properties properties;

    public Properties properties() {
        return properties;
    }

    public void setProperties(Properties properties) {
        this.properties = properties;
    }

    public Map<String, Integer> FeeStructure() {
        return FeeStructure;
    }

    public void setFeeStructure(Map<String, Integer> feeStructure) {
        FeeStructure = feeStructure;
    }


    public List<String> Friends()
    {
        return Friends;
    }

    public void setFriends(List<String> friends)
    {
        Friends = friends;
    }

    @Override
    public String toString() {
        return "SchoolGroup{" +
                "Friends=" + Friends +
                ", FeeStructure=" + FeeStructure +
                ", properties=" + properties +
                '}';
    }
}
