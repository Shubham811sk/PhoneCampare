package com.phoneverdict.config;

import com.phoneverdict.model.Phone;
import com.phoneverdict.repository.PhoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Adds many extra phones on startup. Safe to run alongside DataInitializer:
 * it skips any phone (brand + model) that already exists.
 */
@Component
public class ExtraPhonesInitializer implements CommandLineRunner {

    private final PhoneRepository phoneRepository;
    private final Set<String> existing = new HashSet<>();
    private int imgIndex = 0;

    private static final String[] IMAGES = {
        "https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?w=500&auto=format&fit=crop&q=80",
        "https://images.unsplash.com/photo-1592750475338-74b7b21085ab?w=500&auto=format&fit=crop&q=80",
        "https://images.unsplash.com/photo-1580910051074-3eb694886505?w=500&auto=format&fit=crop&q=80",
        "https://images.unsplash.com/photo-1598327105666-5b89351aff97?w=500&auto=format&fit=crop&q=80",
        "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500&auto=format&fit=crop&q=80",
        "https://images.unsplash.com/photo-1565849904461-04a58ad377e0?w=500&auto=format&fit=crop&q=80",
        "https://images.unsplash.com/photo-1574944985070-8f3ebc6b79d2?w=500&auto=format&fit=crop&q=80",
        "https://images.unsplash.com/photo-1546868871-7041f2a55e12?w=500&auto=format&fit=crop&q=80",
        "https://images.unsplash.com/photo-1567581935884-3349723552ca?w=500&auto=format&fit=crop&q=80",
        "https://images.unsplash.com/photo-1512499617640-c74ae3a79d37?w=500&auto=format&fit=crop&q=80"
    };

    @Autowired
    public ExtraPhonesInitializer(PhoneRepository phoneRepository) {
        this.phoneRepository = phoneRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        for (Phone p : phoneRepository.findAll()) {
            existing.add(key(p.getBrand(), p.getModel()));
        }

        // ---------------- Realme ----------------
        add("Realme", "8", 14999, 2021, 4, "6.4 inches", "90Hz", "Super AMOLED", "MediaTek Helio G95", "6 GB", "128 GB",
            "64 MP", "16 MP", "5000 mAh", "30W Dart Charge", "Android 11 (Realme UI 2.0)", false, "None", "177g",
            "Bright Super AMOLED screen;Good battery life;Fast 30W charging in the box;Slim and light body",
            "Only 4G, no 5G;No water resistance;Average low-light camera;Old Android 11 at launch",
            6.8, 7.0, 8.0, 7.8, 8.2);
        add("Realme", "12 Pro+", 29999, 2024, 1, "6.7 inches", "120Hz", "Curved AMOLED", "Snapdragon 7s Gen 2", "8 GB", "256 GB",
            "50 MP OIS", "32 MP", "5000 mAh", "67W SUPERVOOC", "Android 14 (Realme UI 5)", true, "IP65", "196g",
            "64MP periscope telephoto at this price;Luxury watch inspired design;Bright curved display",
            "Processor is only mid range;No wireless charging",
            7.8, 8.6, 8.0, 8.6, 8.7);
        add("Realme", "Narzo 70 Pro 5G", 19999, 2024, 3, "6.67 inches", "120Hz", "AMOLED", "MediaTek Dimensity 7050", "8 GB", "128 GB",
            "50 MP Sony IMX890 OIS", "16 MP", "5000 mAh", "67W SUPERVOOC", "Android 14 (Realme UI 5)", true, "IP54", "188g",
            "Flagship Sony IMX890 sensor with OIS;Fast 67W charging;Good AMOLED display",
            "Average gaming performance;Plastic build",
            7.2, 8.0, 7.9, 8.3, 8.8);
        add("Realme", "11 Pro+", 27999, 2023, 6, "6.7 inches", "120Hz", "Curved AMOLED", "MediaTek Dimensity 7050", "8 GB", "256 GB",
            "200 MP OIS", "32 MP", "5000 mAh", "100W SUPERVOOC", "Android 13 (Realme UI 4)", true, "IP54", "183g",
            "200MP main camera;100W charging in the box;Premium vegan leather design",
            "Ultrawide camera is weak;Android updates are limited",
            7.3, 8.1, 8.2, 8.5, 8.6);
        add("Realme", "P1 Pro 5G", 19999, 2024, 4, "6.7 inches", "120Hz", "Curved AMOLED", "Snapdragon 6 Gen 1", "8 GB", "128 GB",
            "50 MP Sony LYT-600", "16 MP", "5000 mAh", "45W SUPERVOOC", "Android 14 (Realme UI 5)", true, "IP65", "190g",
            "Very bright 2000 nits display;Rain Water Touch;Good value",
            "Only a single useful camera;Average chipset",
            6.9, 7.5, 7.8, 8.6, 8.5);
        add("Realme", "Narzo N65 5G", 11499, 2024, 5, "6.67 inches", "120Hz", "LCD", "MediaTek Dimensity 6300", "4 GB", "128 GB",
            "50 MP", "8 MP", "5000 mAh", "15W", "Android 14 (Realme UI 5)", true, "IP54", "199g",
            "120Hz display under 12K;5G support;Strong battery",
            "Slow 15W charging;Basic camera",
            6.0, 6.5, 7.8, 7.0, 8.4);

        // ---------------- Redmi / Xiaomi / Poco ----------------
        add("Xiaomi", "Redmi Note 13 Pro", 25999, 2024, 1, "6.67 inches", "120Hz", "AMOLED", "Snapdragon 7s Gen 2", "8 GB", "128 GB",
            "200 MP OIS", "16 MP", "5100 mAh", "67W Turbo Charge", "Android 13 (MIUI 14)", true, "IP54", "187g",
            "200MP camera with OIS;Bright AMOLED screen;Fast charging",
            "Preinstalled apps;Weak secondary cameras",
            7.4, 8.2, 8.2, 8.7, 8.6);
        add("Xiaomi", "Redmi Note 14 Pro+", 29999, 2024, 12, "6.67 inches", "120Hz", "AMOLED", "Snapdragon 7s Gen 3", "8 GB", "256 GB",
            "50 MP Light Fusion 800", "20 MP", "6200 mAh", "90W HyperCharge", "Android 14 (HyperOS)", true, "IP68", "205g",
            "Big 6200mAh battery;90W charging;IP68 water resistance;Good telephoto for the price",
            "Heavy phone;HyperOS ads and bloatware",
            7.8, 8.4, 9.0, 8.8, 9.0);
        add("Xiaomi", "Redmi 13C", 9999, 2023, 12, "6.74 inches", "90Hz", "LCD", "MediaTek Helio G85", "4 GB", "128 GB",
            "50 MP", "5 MP", "5000 mAh", "18W", "Android 13 (MIUI 14)", false, "None", "192g",
            "Very low price;Good battery life;90Hz screen",
            "4G only;Slow performance;Plastic body",
            5.0, 5.8, 7.8, 6.2, 8.0);
        add("Xiaomi", "14", 69999, 2024, 3, "6.36 inches", "120Hz", "LTPO AMOLED", "Snapdragon 8 Gen 3", "12 GB", "256 GB",
            "50 MP Leica Summilux", "32 MP", "4610 mAh", "90W HyperCharge", "Android 14 (HyperOS)", true, "IP68", "188g",
            "Compact flagship;Excellent Leica cameras;Very fast charging",
            "Battery is average;Pricey",
            9.3, 9.2, 8.2, 9.3, 8.4);
        add("Poco", "X6 Pro", 26999, 2024, 1, "6.67 inches", "120Hz", "1.5K AMOLED", "MediaTek Dimensity 8300 Ultra", "8 GB", "256 GB",
            "64 MP OIS", "16 MP", "5000 mAh", "67W", "Android 14 (HyperOS)", true, "None", "186g",
            "Flagship level performance for the price;Excellent AMOLED display;Fast charging",
            "No water resistance;Camera is average",
            8.8, 7.6, 8.0, 8.8, 9.3);
        add("Poco", "F6", 29999, 2024, 5, "6.67 inches", "120Hz", "1.5K AMOLED", "Snapdragon 8s Gen 3", "8 GB", "256 GB",
            "50 MP Sony IMX882 OIS", "20 MP", "5000 mAh", "90W HyperCharge", "Android 14 (HyperOS)", true, "IP64", "179g",
            "Gaming performance king under 30K;90W charging in the box;Bright display",
            "Camera not as good as rivals;Bloatware",
            9.0, 7.8, 8.2, 8.8, 9.4);
        add("Poco", "M6 Pro 5G", 9999, 2023, 8, "6.79 inches", "90Hz", "LCD", "Snapdragon 4 Gen 2", "4 GB", "128 GB",
            "50 MP", "8 MP", "5000 mAh", "18W", "Android 13 (MIUI 14)", true, "None", "199g",
            "Cheapest 5G phone with a big screen;Large 5000mAh battery",
            "Slow 18W charging;Plastic body;Basic camera",
            5.5, 6.0, 7.8, 6.8, 8.3);

        // ---------------- Samsung ----------------
        add("Samsung", "Galaxy S24", 74999, 2024, 1, "6.2 inches", "120Hz", "Dynamic AMOLED 2X", "Exynos 2400", "8 GB", "128 GB",
            "50 MP OIS", "12 MP", "4000 mAh", "25W Wired, 15W Wireless", "Android 14 (One UI 6.1)", true, "IP68", "167g",
            "Compact and premium;7 years of updates;Great display and Galaxy AI",
            "Battery is small;Slow charging",
            9.0, 8.8, 7.2, 9.3, 7.6);
        add("Samsung", "Galaxy S24 Ultra", 129999, 2024, 1, "6.8 inches", "120Hz", "Dynamic AMOLED 2X", "Snapdragon 8 Gen 3 for Galaxy", "12 GB", "256 GB",
            "200 MP OIS", "12 MP", "5000 mAh", "45W Wired, 15W Wireless", "Android 14 (One UI 6.1)", true, "IP68", "232g",
            "Titanium frame;S-Pen;Best zoom cameras;7 years of updates",
            "Very expensive;Heavy",
            9.5, 9.5, 8.6, 9.7, 7.4);
        add("Samsung", "Galaxy M35 5G", 19999, 2024, 7, "6.6 inches", "120Hz", "Super AMOLED", "Exynos 1380", "6 GB", "128 GB",
            "50 MP OIS", "13 MP", "6000 mAh", "25W", "Android 14 (One UI 6.1)", true, "None", "222g",
            "Huge 6000mAh battery;Super AMOLED display;4 OS updates",
            "Heavy;Slow 25W charging;No charger in the box",
            6.8, 7.4, 9.0, 8.4, 8.2);
        add("Samsung", "Galaxy A35", 30999, 2024, 3, "6.6 inches", "120Hz", "Super AMOLED", "Exynos 1380", "8 GB", "128 GB",
            "50 MP OIS", "13 MP", "5000 mAh", "25W", "Android 14 (One UI 6.1)", true, "IP67", "209g",
            "Premium design;IP67;4 OS updates",
            "Price is high for the chipset;No charger in the box",
            6.9, 7.6, 8.2, 8.3, 7.4);

        // ---------------- Apple ----------------
        add("Apple", "iPhone 15", 69900, 2023, 9, "6.1 inches", "60Hz", "Super Retina XDR OLED", "A16 Bionic", "6 GB", "128 GB",
            "48 MP", "12 MP", "3349 mAh", "20W Wired, 15W MagSafe", "iOS 17", true, "IP68", "171g",
            "Dynamic Island;USB-C;Great 48MP camera",
            "60Hz screen;Average battery",
            9.0, 8.7, 7.4, 7.6, 7.6);
        add("Apple", "iPhone 13", 49900, 2021, 9, "6.1 inches", "60Hz", "Super Retina XDR OLED", "A15 Bionic", "4 GB", "128 GB",
            "12 MP dual", "12 MP", "3240 mAh", "20W Wired, 15W MagSafe", "iOS 15", true, "IP68", "174g",
            "Still very fast;Reliable cameras;Good resale value",
            "60Hz display;Slow charging;Old design",
            8.5, 8.0, 7.3, 7.4, 7.8);
        add("Apple", "iPhone 16e", 59900, 2025, 2, "6.1 inches", "60Hz", "Super Retina XDR OLED", "A18", "8 GB", "128 GB",
            "48 MP Fusion", "12 MP", "4005 mAh", "20W Wired", "iOS 18", true, "IP68", "167g",
            "Cheapest Apple Intelligence iPhone;A18 chip;Good battery for its size",
            "Single rear camera;No MagSafe;60Hz",
            9.2, 8.2, 8.3, 7.4, 7.9);

        // ---------------- OnePlus ----------------
        add("OnePlus", "12", 64999, 2024, 1, "6.82 inches", "120Hz", "LTPO AMOLED", "Snapdragon 8 Gen 3", "12 GB", "256 GB",
            "50 MP Sony LYT-808", "32 MP", "5400 mAh", "100W SUPERVOOC, 50W Wireless", "Android 14 (OxygenOS 14)", true, "IP65", "220g",
            "Top performance;Super fast charging;Great Hasselblad cameras",
            "Heavy;IP65 only",
            9.5, 9.0, 9.4, 9.5, 8.8);
        add("OnePlus", "12R", 39999, 2024, 1, "6.78 inches", "120Hz", "LTPO AMOLED", "Snapdragon 8 Gen 2", "8 GB", "128 GB",
            "50 MP OIS", "16 MP", "5500 mAh", "100W SUPERVOOC", "Android 14 (OxygenOS 14)", true, "IP64", "207g",
            "Flagship chip at a mid price;Huge battery;Charger in the box",
            "No telephoto;No wireless charging",
            9.0, 8.0, 9.3, 9.0, 9.2);
        add("OnePlus", "Nord CE4", 24999, 2024, 4, "6.7 inches", "120Hz", "AMOLED", "Snapdragon 7 Gen 3", "8 GB", "128 GB",
            "50 MP Sony LYT-600 OIS", "16 MP", "5500 mAh", "100W SUPERVOOC", "Android 14 (OxygenOS 14)", true, "None", "186g",
            "100W charging;Strong battery;Clean software",
            "Average camera;No water resistance",
            8.0, 7.6, 9.2, 8.4, 9.2);
        add("OnePlus", "Nord CE4 Lite 5G", 17999, 2024, 6, "6.67 inches", "120Hz", "AMOLED", "Snapdragon 695", "8 GB", "128 GB",
            "50 MP Sony LYT-600 OIS", "16 MP", "5500 mAh", "80W SUPERVOOC", "Android 14 (OxygenOS 14)", true, "IP54", "191g",
            "Fast 80W charging;AMOLED display;Good battery",
            "Older chipset;Average low-light camera",
            6.3, 7.2, 9.0, 8.2, 8.8);

        // ---------------- Vivo / iQOO ----------------
        add("Vivo", "V40", 34999, 2024, 8, "6.78 inches", "120Hz", "Curved AMOLED", "Snapdragon 7 Gen 3", "8 GB", "128 GB",
            "50 MP ZEISS OIS", "50 MP", "5500 mAh", "80W FlashCharge", "Android 14 (Funtouch OS 14)", true, "IP68", "190g",
            "ZEISS camera system;50MP selfie camera;IP68",
            "Funtouch OS has bloatware;Price is high",
            7.9, 8.8, 8.8, 9.0, 7.9);
        add("Vivo", "T3 5G", 19999, 2024, 3, "6.67 inches", "120Hz", "AMOLED", "MediaTek Dimensity 7200", "8 GB", "128 GB",
            "50 MP Sony IMX882 OIS", "16 MP", "5000 mAh", "44W FlashCharge", "Android 14 (Funtouch OS 14)", true, "IP64", "188g",
            "Bright AMOLED display;Good main camera;Slim design",
            "44W charging is slow;Preinstalled apps",
            7.4, 7.8, 8.0, 8.5, 8.6);
        add("iQOO", "Neo 9 Pro", 36999, 2024, 2, "6.78 inches", "144Hz", "AMOLED", "Snapdragon 8 Gen 2", "8 GB", "128 GB",
            "50 MP Sony IMX920 OIS", "16 MP", "5160 mAh", "120W FlashCharge", "Android 14 (Funtouch OS 14)", true, "None", "190g",
            "Gaming performance with a Q1 chip;120W charging;144Hz display",
            "No water resistance;No wireless charging",
            9.2, 8.0, 8.8, 8.8, 9.0);
        add("iQOO", "Z9 5G", 19999, 2024, 3, "6.67 inches", "120Hz", "AMOLED", "MediaTek Dimensity 7200", "8 GB", "128 GB",
            "50 MP Sony IMX882 OIS", "16 MP", "5000 mAh", "44W FlashCharge", "Android 14 (Funtouch OS 14)", true, "None", "185g",
            "Strong performance for the price;OIS camera;Good display",
            "Slow 44W charging;Plastic back",
            7.6, 7.6, 8.0, 8.4, 8.8);

        // ---------------- Oppo ----------------
        add("Oppo", "Reno 12 Pro", 36999, 2024, 7, "6.7 inches", "120Hz", "Curved AMOLED", "MediaTek Dimensity 7300 Energy", "12 GB", "256 GB",
            "50 MP OIS", "50 MP", "5000 mAh", "80W SUPERVOOC", "Android 14 (ColorOS 14.1)", true, "IP65", "180g",
            "AI portrait features;Excellent 50MP selfie camera;Stylish slim body",
            "Chipset is mid range;Price is high",
            7.4, 8.4, 8.0, 8.8, 7.6);
        add("Oppo", "F27 Pro+", 27999, 2024, 6, "6.7 inches", "120Hz", "AMOLED", "MediaTek Dimensity 7050", "8 GB", "128 GB",
            "64 MP", "16 MP", "5000 mAh", "67W SUPERVOOC", "Android 14 (ColorOS 14)", true, "IP69", "177g",
            "IP69 water resistance;Tough Gorilla Glass build;Light body",
            "Average performance;Camera is basic",
            7.0, 7.4, 7.9, 8.4, 7.8);

        // ---------------- Motorola ----------------
        add("Motorola", "Moto G85 5G", 17999, 2024, 7, "6.67 inches", "120Hz", "pOLED", "Snapdragon 6s Gen 3", "8 GB", "128 GB",
            "50 MP OIS", "32 MP", "5000 mAh", "33W TurboPower", "Android 14 (Hello UI)", true, "IP52", "172g",
            "Curved pOLED display;Clean software;Light and slim",
            "Slow charging;Average chipset",
            6.8, 7.6, 7.8, 8.6, 8.6);
        add("Motorola", "Moto G54 5G", 15999, 2023, 9, "6.5 inches", "120Hz", "LCD", "MediaTek Dimensity 7020", "8 GB", "128 GB",
            "50 MP OIS", "16 MP", "6000 mAh", "33W TurboPower", "Android 13", true, "None", "202g",
            "Big 6000mAh battery;Clean Android;120Hz display",
            "LCD screen;Heavy;Slow charging",
            6.3, 7.0, 8.8, 7.3, 8.3);

        // ---------------- Google ----------------
        add("Google", "Pixel 8a", 52999, 2024, 5, "6.1 inches", "120Hz", "OLED", "Google Tensor G3", "8 GB", "128 GB",
            "64 MP", "13 MP", "4492 mAh", "18W Wired, 7.5W Wireless", "Android 14", true, "IP67", "188g",
            "Best camera in its price range;7 years of updates;Clean software",
            "Slow charging;Tensor heats up",
            7.8, 9.0, 7.6, 8.6, 7.8);
        add("Google", "Pixel 9", 79999, 2024, 8, "6.3 inches", "120Hz", "Actua OLED", "Google Tensor G4", "12 GB", "256 GB",
            "50 MP", "10.5 MP", "4700 mAh", "27W Wired, 15W Wireless", "Android 15", true, "IP68", "198g",
            "Excellent computational photography;7 years of updates;Bright display",
            "Slow charging;Gaming performance is average",
            8.5, 9.4, 8.0, 9.3, 7.9);

        // ---------------- Nothing ----------------
        add("Nothing", "Phone (2a)", 23999, 2024, 3, "6.7 inches", "120Hz", "AMOLED", "MediaTek Dimensity 7200 Pro", "8 GB", "128 GB",
            "50 MP dual", "32 MP", "5000 mAh", "45W", "Android 14 (Nothing OS 2.5)", true, "IP54", "190g",
            "Unique Glyph interface;Clean software;Smooth performance",
            "Camera is average in low light;No charger in the box",
            7.6, 7.8, 8.2, 8.6, 8.8);
        add("Nothing", "Phone (2)", 44999, 2023, 7, "6.7 inches", "120Hz", "LTPO OLED", "Snapdragon 8+ Gen 1", "8 GB", "128 GB",
            "50 MP Sony IMX890 OIS", "32 MP", "4700 mAh", "45W Wired, 15W Wireless", "Android 13 (Nothing OS 2.0)", true, "IP54", "201g",
            "Iconic transparent design;Flagship chipset;Wireless charging",
            "Battery is average;Price has dropped, older chip",
            8.8, 8.4, 7.8, 8.9, 7.8);

        // ---------------- Infinix / Tecno ----------------
        add("Infinix", "Note 40 Pro 5G", 21999, 2024, 4, "6.78 inches", "120Hz", "AMOLED", "MediaTek Dimensity 7020", "8 GB", "256 GB",
            "108 MP OIS", "32 MP", "5000 mAh", "100W All-Round FastCharge", "Android 14 (XOS 14)", true, "None", "195g",
            "100W charging;Wireless charging support;Large AMOLED display",
            "Average chipset;Software is cluttered",
            6.6, 7.4, 8.2, 8.3, 8.4);
        add("Tecno", "Pova 6 Pro 5G", 19999, 2024, 3, "6.78 inches", "120Hz", "AMOLED", "MediaTek Dimensity 6080", "8 GB", "256 GB",
            "108 MP", "32 MP", "6000 mAh", "70W", "Android 14 (HiOS 14)", true, "None", "195g",
            "Huge 6000mAh battery;Fast 70W charging;Unique LED light design",
            "Basic chipset;Skin has bloatware",
            6.0, 7.2, 9.0, 8.2, 8.3);
    }

    // ---------------------------------------------------------------

    private String key(String brand, String model) {
        return (brand + "|" + model).toLowerCase();
    }

    private void add(String brand, String model, double price, int year, int month,
                     String displaySize, String refreshRate, String panel, String processor,
                     String ram, String storage, String mainCamera, String frontCamera,
                     String battery, String charging, String os, boolean fiveG,
                     String waterResistance, String weight, String pros, String cons,
                     double perf, double cam, double batt, double disp, double value) {

        if (existing.contains(key(brand, model))) {
            return;
        }

        Phone p = new Phone();
        p.setBrand(brand);
        p.setModel(model);
        p.setPrice(price);
        p.setImageUrl(IMAGES[imgIndex++ % IMAGES.length]);
        p.setReleaseDate(LocalDate.of(year, month, 1));
        p.setDisplaySize(displaySize);
        p.setResolution("FHD+ / QHD+");
        p.setRefreshRate(refreshRate);
        p.setPanelType(panel);
        p.setProcessor(processor);
        p.setRam(ram);
        p.setStorage(storage);
        p.setGpu("Integrated GPU");
        p.setMainCamera(mainCamera);
        p.setUltrawideCamera("Ultrawide / Depth sensor");
        p.setTelephotoCamera("N/A");
        p.setFrontCamera(frontCamera);
        p.setBattery(battery);
        p.setChargingSpeed(charging);
        p.setOs(os);
        p.setFiveG(fiveG);
        p.setWifi("Wi-Fi 6");
        p.setBluetooth("5.3");
        p.setNfc(true);
        p.setWaterResistance(waterResistance);
        p.setWeight(weight);
        p.setColors("Multiple colors available");
        p.setPros(pros);
        p.setCons(cons);
        p.setPerformanceScore(perf);
        p.setCameraScore(cam);
        p.setBatteryScore(batt);
        p.setDisplayScore(disp);
        p.setValueScore(value);
        phoneRepository.save(p);

        existing.add(key(brand, model));
    }
}
