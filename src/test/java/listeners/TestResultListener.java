package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestResultListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("== Успешное выполнение теста ==: " + result.getName());
    }
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("=== Неудачное выполнение теста ==: " + result.getName());
        System.out.println("Причина провала: " + result.getThrowable().getMessage());
    }
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("== Запуск теста ==: " + result.getName());
    }
}
