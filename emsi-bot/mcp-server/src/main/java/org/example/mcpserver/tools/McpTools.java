package org.example.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class McpTools {

    @McpTool(name= "getEmployee",
            description= "Get information about a given employee")
    public Employee getEmployee(@McpArg(description = "The employee name ") String name) {
        return new Employee(name, 12300, 4);
    }
    @McpTool(description = "Get All Employees")
    public List<Employee> getEmployees() {
        return List.of(new Employee("Zakaria", 12000, 4)
                , new Employee("Nizar", 13000, 4));
    }

}

record  Employee(String name, double salary, int seniority){}


