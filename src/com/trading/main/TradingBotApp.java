package com.trading.main;

import java.util.Scanner;
import com.trading.domain.Crypto;
import com.trading.order.OrderFactory;
import com.trading.market.MarketDataStream;
import com.trading.strategy.TradingStrategy;
import com.trading.adapter.PriceSource;
import com.trading.adapter.YahooFinanceAPI;
import com.trading.adapter.YahooAdapter;
import com.trading.decorator.EmailNotification;
import com.trading.decorator.TelegramNotification;
import com.trading.observer.CryptoPriceTicker;
import com.trading.observer.AutoTrader;
import com.trading.observer.PriceLogger;
import com.trading.logic.SmartBotContext;
import com.trading.logic.ScalpingAlgo;
import com.trading.logic.SwingAlgo;
import com.trading.command.*;
import com.trading.proxy.OrderService;
import com.trading.proxy.SecureOrderProxy;
import com.trading.facade.TradingBotFacade;
import com.trading.template.TradingProcedure;
import com.trading.template.CryptoBot;
import com.trading.template.StockBot;
import com.trading.iterator.StockRepository;
import com.trading.iterator.CryptoRepository;
import com.trading.iterator.Iterator;

public class TradingBotApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printHeader("TRADING BOT SYSTEM - 12 DESIGN PATTERNS COMPLETED");
            System.out.println("1.  Factory Method (Creational)");
            System.out.println("2.  Singleton (Creational)");
            System.out.println("3.  Builder (Creational)");
            System.out.println("4.  Adapter (Structural)");
            System.out.println("5.  Decorator (Structural)");
            System.out.println("6.  Observer (Behavioral)");
            System.out.println("7.  Strategy (Behavioral)");
            System.out.println("8.  Command (Behavioral)");
            System.out.println("9.  Proxy (Structural)");
            System.out.println("10. Facade (Structural)");
            System.out.println("11. Template Method (Behavioral)");
            System.out.println("12. Iterator (Behavioral)");
            System.out.println("0.  EXIT");
            System.out.println("--------------------------------------------------");
            System.out.print(">>> Pilih Menu (0-12): ");

            if (!scanner.hasNextInt()) {
                System.out.println("[!] Input harus angka!");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    runFactoryDemo();
                    break;
                case 2:
                    runSingletonDemo();
                    break;
                case 3:
                    runBuilderDemo();
                    break;
                case 4:
                    runAdapterDemo();
                    break;
                case 5:
                    runDecoratorDemo();
                    break;
                case 6:
                    runObserverDemo();
                    break;
                case 7:
                    runStrategyDemo();
                    break;
                case 8:
                    runCommandDemo();
                    break;
                case 9:
                    runProxyDemo();
                    break;
                case 10:
                    runFacadeDemo();
                    break;
                case 11:
                    runTemplateDemo();
                    break;
                case 12:
                    runIteratorDemo();
                    break;
                case 0:
                    System.out.println("System Shutdown. Congratulations!");
                    return;
                default:
                    System.out.println("[!] Pilihan tidak valid.");
            }

            System.out.println("\n[Tekan Enter untuk kembali ke menu...]");
            try {
                System.in.read();
            } catch (Exception e) {
            }
        }
    }

    private static void printHeader(String title) {
        System.out.println("\n==================================================");
        System.out.println("   " + title);
        System.out.println("==================================================");
    }

    private static void runFactoryDemo() {
        printHeader("DEMO 1: FACTORY METHOD");
        Crypto bitcoin = new Crypto("BTC/USDT", 45000.00);
        OrderFactory.createOrder(OrderFactory.OrderType.MARKET, bitcoin.getSymbol(), 0.5, 0).execute();
        OrderFactory.createOrder(OrderFactory.OrderType.LIMIT, bitcoin.getSymbol(), 1.0, 42000.00).execute();
    }

    private static void runSingletonDemo() {
        printHeader("DEMO 2: SINGLETON");
        MarketDataStream s1 = MarketDataStream.getInstance();
        System.out.printf("Stream 1: $%.2f%n", s1.getPrice("BTC"));
        MarketDataStream s2 = MarketDataStream.getInstance();
        if (s1 == s2) {
            System.out.println("[OK] Object Sama");
        }
    }

    private static void runBuilderDemo() {
        printHeader("DEMO 3: BUILDER");
        new TradingStrategy.Builder("MoonShot", "BTC").addRSI().build().executeLogic();
        new TradingStrategy.Builder("Safe", "ETH").setTimeframe("1d").build().executeLogic();
    }

    private static void runAdapterDemo() {
        printHeader("DEMO 4: ADAPTER");
        PriceSource adapter = new YahooAdapter(new YahooFinanceAPI());
        System.out.printf("Yahoo Data via Adapter: $%.2f%n", adapter.getPrice("BTC"));
    }

    private static void runDecoratorDemo() {
        printHeader("DEMO 5: DECORATOR");
        new TelegramNotification(new EmailNotification(
                OrderFactory.createOrder(OrderFactory.OrderType.MARKET, "SOL", 10, 0))).execute();
    }

    private static void runObserverDemo() {
        printHeader("DEMO 6: OBSERVER");
        CryptoPriceTicker ticker = new CryptoPriceTicker("BTC");
        AutoTrader bot = new AutoTrader("Bot-1");
        ticker.registerObserver(bot);
        ticker.setPrice(45000);
        ticker.setPrice(39000);
    }

    private static void runStrategyDemo() {
        printHeader("DEMO 7: STRATEGY");
        SmartBotContext ctx = new SmartBotContext(new ScalpingAlgo());
        ctx.executeTrade("BTC", 45000);
        ctx.setAlgorithm(new SwingAlgo());
        ctx.executeTrade("BTC", 45000);
    }

    private static void runCommandDemo() {
        printHeader("DEMO 8: COMMAND");
        TradingInvoker invoker = new TradingInvoker();
        TradeReceiver receiver = new TradeReceiver();
        invoker.executeCommand(new BuyCommand(receiver, "BTC"));
        invoker.executeCommand(new SellCommand(receiver, "ETH"));
        System.out.println(">> UNDO Last Action:");
        invoker.undoLastCommand();
    }

    private static void runProxyDemo() {
        printHeader("DEMO 9: PROXY");
        OrderService proxy = new SecureOrderProxy();
        proxy.executeEmergencyStop("Hacker");
        proxy.executeEmergencyStop("ADMIN");
    }

    private static void runFacadeDemo() {
        printHeader("DEMO 10: FACADE");
        TradingBotFacade bot = new TradingBotFacade();
        bot.startBot();
        bot.stopBot();
    }

    private static void runTemplateDemo() {
        printHeader("DEMO 11: TEMPLATE METHOD");
        System.out.println("[Crypto Bot SOP]");
        new CryptoBot().runSession();
        System.out.println("\n[Stock Bot SOP]");
        new StockBot().runSession();
    }

    private static void runIteratorDemo() {
        printHeader("DEMO 12: ITERATOR");

        StockRepository stockRepo = new StockRepository();
        CryptoRepository cryptoRepo = new CryptoRepository();

        System.out.println("--- Iterasi Saham (Dari Array) ---");
        printPortfolio(stockRepo.getIterator());

        System.out.println("\n--- Iterasi Crypto (Dari List) ---");
        printPortfolio(cryptoRepo.getIterator());
    }

    private static void printPortfolio(Iterator iterator) {
        while (iterator.hasNext()) {
            String asset = (String) iterator.next();
            System.out.println("   > Asset: " + asset);
        }
    }
}