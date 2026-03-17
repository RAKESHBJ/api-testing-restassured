package tests;

import base.BaseTest;
import constants.Endpoints;
import io.restassured.response.Response;
import listeners.RetryAnalyzer;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import payload.Employee;
import specs.ResponseSpec;
import utils.APIUtils;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

@Listeners(listeners.TestListener.class)
public class EmployeeTests extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void getAllEmployees() {

        Response response = APIUtils.get(Endpoints.GET_ALL);

        response.then()
                .spec(ResponseSpec.getResponseSpec())
                .body(matchesJsonSchemaInClasspath("employeeSchema.json"))
                .log().all();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void createEmployee() {

        Employee emp = new Employee("John", "5000", "30");

        Response response = APIUtils.post(Endpoints.CREATE, emp);

        response.then()
                .spec(ResponseSpec.getResponseSpec())
                .log().all();
    }
}