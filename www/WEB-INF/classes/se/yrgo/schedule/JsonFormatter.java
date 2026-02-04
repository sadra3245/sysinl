package se.yrgo.schedule;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;

public class JsonFormatter implements Formatter {

    private JSONObject JSONAssignment(Assignment assignment) {

        JSONObject JSONAssignment = new JSONObject();

        JSONAssignment.put("date", assignment.getDate());


        JSONObject JSONSubstitute = new JSONObject();

        JSONSubstitute.put("name", assignment.getTeacher().getName());

        JSONAssignment.put("substitute", JSONSubstitute);

        JSONObject JSONSchool = new JSONObject();

        JSONSchool.put("school_name", assignment.getSchool().getName());

        JSONSchool.put("address", assignment.getSchool().getAddress());

        JSONAssignment.put("school", JSONSchool);

        return JSONAssignment;
    }

    public String format(List<Assignment> assignments) {


        if (assignments.isEmpty()) {
            return "[]";
        } else {
            JSONArray JSON = new JSONArray();
            for (Assignment assignment : assignments) {
                JSON.put(JSONAssignment(assignment));
            }
            return JSON.toString(2);
        }
    }


}
