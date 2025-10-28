package app;

import com.bank.service.BankService;

import static spark.Spark.get;
import static spark.Spark.port;
import static spark.Spark.post;
import static spark.Spark.staticFiles;

public class Main {
    public static void main(String[] args) {
        port(4567);
        staticFiles.location("/public");

        BankService service = new BankService();

        get("/", (req, res) -> { res.redirect("/index.html"); return null; });

        post("/create", service::createAccount);
        post("/deposit", service::deposit);
        post("/withdraw", service::withdraw);
        post("/transfer", service::transfer);
        post("/history", service::showHistory);
        post("/view", service::viewAccount);
    }
}
