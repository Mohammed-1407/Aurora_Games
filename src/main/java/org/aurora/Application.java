package org.aurora;

import org.aurora.model.Game;
import org.aurora.model.Genre;
import org.aurora.repository.GameRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner seed(GameRepository repo) {
        return args -> {

            if (repo.count() == 0) {
                // CURATED COLLECTION - 85 BEST GAMES (2010+)

                // === CATEGORY 1 (3) ===
                Game g1 = new Game("g1", "The Legend of Zelda: Breath of the Wild", "Nintendo", "Revolutionary open-world Zelda adventure.", 59.99, Genre.ADVENTURE, LocalDate.of(2017, 3, 3), "/images/g1_cover.png");
                g1.setPopularityScore(99);
                g1.addScreenshot("/images/g1_ss1.png");
                g1.addScreenshot("/images/g1_ss2.png");
                g1.addScreenshot("/images/g1_ss3.png");
                repo.save(g1);

                Game g2 = new Game("g2", "The Witcher 3: Wild Hunt", "CD PROJEKT RED", "Epic open-world RPG masterpiece.", 39.99, Genre.RPG, LocalDate.of(2015, 5, 19), "/images/g2_cover.png");
                g2.setPopularityScore(98);
                g2.addScreenshot("/images/g2_ss1.png");
                g2.addScreenshot("/images/g2_ss2.png");
                g2.addScreenshot("/images/g2_ss3.png");
                g2.addScreenshot("/images/g2_ss4.png");
                g2.addScreenshot("/images/g2_ss5.png");
                g2.addScreenshot("/images/g2_ss6.png");
                repo.save(g2);

                Game g3 = new Game("g3", "Red Dead Redemption 2", "Rockstar Games", "Stunning Western epic.", 59.99, Genre.ACTION, LocalDate.of(2018, 10, 26), "/images/g3_cover.png");
                g3.setPopularityScore(98);
                g3.addScreenshot("/images/g3_ss1.png");
                g3.addScreenshot("/images/g3_ss2.png");
                g3.addScreenshot("/images/g3_ss3.png");
                g3.addScreenshot("/images/g3_ss4.png");
                g3.addScreenshot("/images/g3_ss5.png");
                g3.addScreenshot("/images/g3_ss6.png");
                repo.save(g3);

                // === CATEGORY 2 (3) ===
                Game g4 = new Game("g4", "God of War", "Santa Monica Studio", "Norse mythology father-son journey.", 49.99, Genre.ACTION, LocalDate.of(2018, 4, 20), "/images/g4_cover.png");
                g4.setPopularityScore(96);
                g4.addScreenshot("/images/g4_ss1.png");
                g4.addScreenshot("/images/g4_ss2.png");
                g4.addScreenshot("/images/g4_ss3.png");
                g4.addScreenshot("/images/g4_ss4.png");
                g4.addScreenshot("/images/g4_ss5.png");
                g4.addScreenshot("/images/g4_ss6.png");
                repo.save(g4);

                Game g5 = new Game("g5", "The Last of Us Part II", "Naughty Dog", "Emotional post-apocalyptic action.", 59.99, Genre.ACTION, LocalDate.of(2020, 6, 19), "/images/g5_cover.png");
                g5.setPopularityScore(95);
                g5.addScreenshot("/images/g5_ss1.png");
                g5.addScreenshot("/images/g5_ss2.png");
                g5.addScreenshot("/images/g5_ss3.png");
                g5.addScreenshot("/images/g5_ss4.png");
                g5.addScreenshot("/images/g5_ss5.png");
                g5.addScreenshot("/images/g5_ss6.png");
                repo.save(g5);

                Game g6 = new Game("g6", "Hades", "Supergiant Games", "Perfect roguelike with Greek mythology.", 24.99, Genre.INDIE, LocalDate.of(2020, 9, 17), "/images/g6_cover.png");
                g6.setPopularityScore(95);
                g6.addScreenshot("/images/g6_ss1.png");
                g6.addScreenshot("/images/g6_ss2.png");
                g6.addScreenshot("/images/g6_ss3.png");
                g6.addScreenshot("/images/g6_ss4.png");
                repo.save(g6);

                // === CATEGORY 3 (3) ===
                Game g7 = new Game("g7", "Ghost of Tsushima", "Sucker Punch", "Beautiful samurai adventure.", 59.99, Genre.ACTION, LocalDate.of(2020, 7, 17), "/images/g7_cover.png");
                g7.setPopularityScore(93);
                g7.addScreenshot("/images/g7_ss1.png");
                g7.addScreenshot("/images/g7_ss2.png");
                g7.addScreenshot("/images/g7_ss3.png");
                g7.addScreenshot("/images/g7_ss4.png");
                repo.save(g7);

                Game g8 = new Game("g8", "Horizon Zero Dawn", "Guerrilla Games", "Hunt robot dinosaurs.", 49.99, Genre.ADVENTURE, LocalDate.of(2017, 2, 28), "/images/g8_cover.png");
                g8.setPopularityScore(92);
                g8.addScreenshot("/images/g8_ss1.png");
                g8.addScreenshot("/images/g8_ss2.png");
                g8.addScreenshot("/images/g8_ss3.png");
                g8.addScreenshot("/images/g8_ss4.png");
                repo.save(g8);

                Game g9 = new Game("g9", "Persona 5 Royal", "Atlus", "Stylish JRPG phantom thieves.", 59.99, Genre.RPG, LocalDate.of(2019, 10, 31), "/images/g9_cover.png");
                g9.setPopularityScore(94);
                g9.addScreenshot("/images/g9_ss1.png");
                g9.addScreenshot("/images/g9_ss2.png");
                g9.addScreenshot("/images/g9_ss3.png");
                g9.addScreenshot("/images/g9_ss4.png");
                repo.save(g9);

                // === HORROR (3) ===
                Game g10 = new Game("g10", "Resident Evil 4 Remake", "Capcom", "Stunning horror remake.", 59.99, Genre.HORROR, LocalDate.of(2023, 3, 24), "/images/g10_cover.png");
                g10.setPopularityScore(94);
                g10.addScreenshot("/images/g10_ss1.png");
                g10.addScreenshot("/images/g10_ss2.png");
                g10.addScreenshot("/images/g10_ss3.png");
                g10.addScreenshot("/images/g10_ss4.png");
                repo.save(g10);

                Game g11 = new Game("g11", "Resident Evil 2 Remake", "Capcom", "Survival horror classic rebuilt.", 39.99, Genre.HORROR, LocalDate.of(2019, 1, 25), "/images/g11_cover.png");
                g11.setPopularityScore(93);
                g11.addScreenshot("/images/g11_ss1.png");
                g11.addScreenshot("/images/g11_ss2.png");
                g11.addScreenshot("/images/g11_ss3.png");
                g11.addScreenshot("/images/g11_ss4.png");
                repo.save(g11);

                Game g12 = new Game("g12", "Resident Evil Village", "Capcom", "Gothic horror with vampires.", 39.99, Genre.HORROR, LocalDate.of(2021, 5, 7), "/images/g12_cover.png");
                g12.setPopularityScore(90);
                g12.addScreenshot("/images/g12_ss1.png");
                g12.addScreenshot("/images/g12_ss2.png");
                g12.addScreenshot("/images/g12_ss3.png");
                g12.addScreenshot("/images/g12_ss4.png");
                repo.save(g12);

                // === ACTION (3) ===
                Game g13 = new Game("g13", "Doom Eternal", "id Software", "Relentless demon-slaying.", 39.99, Genre.ACTION, LocalDate.of(2020, 3, 20), "/images/g13_cover.png");
                g13.setPopularityScore(92);
                g13.addScreenshot("/images/g13_ss1.png");
                g13.addScreenshot("/images/g13_ss2.png");
                g13.addScreenshot("/images/g13_ss3.png");
                g13.addScreenshot("/images/g13_ss4.png");
                repo.save(g13);

                Game g14 = new Game("g14", "Devil May Cry 5", "Capcom", "Stylish demon-slaying.", 29.99, Genre.ACTION, LocalDate.of(2019, 3, 8), "/images/g14_cover.png");
                g14.setPopularityScore(90);
                g14.addScreenshot("/images/g14_ss1.png");
                g14.addScreenshot("/images/g14_ss2.png");
                g14.addScreenshot("/images/g14_ss3.png");
                g14.addScreenshot("/images/g14_ss4.png");
                repo.save(g14);

                Game g15 = new Game("g15", "Control", "Remedy Entertainment", "Supernatural reality-bending action.", 29.99, Genre.ACTION, LocalDate.of(2019, 8, 27), "/images/g15_cover.png");
                g15.setPopularityScore(89);
                g15.addScreenshot("/images/g15_ss1.png");
                g15.addScreenshot("/images/g15_ss2.png");
                g15.addScreenshot("/images/g15_ss3.png");
                g15.addScreenshot("/images/g15_ss4.png");
                g15.addScreenshot("/images/g15_ss5.png");
                repo.save(g15);

                // === INDIE (3) ===
                Game g16 = new Game("g16", "Hollow Knight", "Team Cherry", "Hand-drawn Metroidvania.", 14.99, Genre.INDIE, LocalDate.of(2017, 2, 24), "/images/g16_cover.png");
                g16.setPopularityScore(94);
                g16.addScreenshot("/images/g16_ss1.png");
                g16.addScreenshot("/images/g16_ss2.png");
                g16.addScreenshot("/images/g16_ss3.png");
                g16.addScreenshot("/images/g16_ss4.png");
                g16.addScreenshot("/images/g16_ss5.png");
                g16.addScreenshot("/images/g16_ss6.png");
                repo.save(g16);

                Game g17 = new Game("g17", "Celeste", "Maddy Makes Games", "Challenging platformer.", 19.99, Genre.INDIE, LocalDate.of(2018, 1, 25), "/images/g17_cover.png");
                g17.setPopularityScore(93);
                g17.addScreenshot("/images/g17_ss1.png");
                g17.addScreenshot("/images/g17_ss2.png");
                g17.addScreenshot("/images/g17_ss3.png");
                repo.save(g17);

                Game g18 = new Game("g18", "Undertale", "Toby Fox", "Revolutionary pacifist RPG.", 9.99, Genre.RPG, LocalDate.of(2015, 9, 15), "/images/g18_cover.png");
                g18.setPopularityScore(94);
                g18.addScreenshot("/images/g18_ss1.png");
                g18.addScreenshot("/images/g18_ss2.png");
                g18.addScreenshot("/images/g18_ss3.png");
                repo.save(g18);

                // === MULTIPLAYER GIANTS (3) ===
                Game g19 = new Game("g19", "Counter-Strike 2", "Valve", "Legendary FPS rebuilt.", 0.00, Genre.ACTION, LocalDate.of(2023, 9, 27), "/images/g19_cover.png");
                g19.setPopularityScore(96);
                g19.addScreenshot("/images/g19_ss1.png");
                g19.addScreenshot("/images/g19_ss2.png");
                g19.addScreenshot("/images/g19_ss3.png");
                g19.addScreenshot("/images/g19_ss4.png");
                repo.save(g19);

                Game g20 = new Game("g20", "Minecraft", "Mojang", "Infinite blocky creativity.", 26.95, Genre.ADVENTURE, LocalDate.of(2011, 11, 18), "/images/g20_cover.png");
                g20.setPopularityScore(97);
                g20.addScreenshot("/images/g20_ss1.png");
                g20.addScreenshot("/images/g20_ss2.png");
                g20.addScreenshot("/images/g20_ss3.png");
                repo.save(g20);

                Game g21 = new Game("g21", "Fortnite", "Epic Games", "Cultural phenomenon battle royale.", 0.00, Genre.ACTION, LocalDate.of(2017, 7, 25), "/images/g21_cover.png");
                g21.setPopularityScore(99);
                g21.addScreenshot("/images/g21_ss1.png");
                g21.addScreenshot("/images/g21_ss2.png");
                g21.addScreenshot("/images/g21_ss3.png");
                g21.addScreenshot("/images/g21_ss4.png");
                repo.save(g21);

                // === SPORTS & RACING (3) ===
                Game g22 = new Game("g22", "Rocket League", "Psyonix", "Cars meet soccer.", 0.00, Genre.SPORTS, LocalDate.of(2015, 7, 7), "/images/g22_cover.png");
                g22.setPopularityScore(90);
                g22.addScreenshot("/images/g22_ss1.png");
                g22.addScreenshot("/images/g22_ss2.png");
                g22.addScreenshot("/images/g22_ss3.png");
                repo.save(g22);

                Game g23 = new Game("g23", "Forza Horizon 5", "Playground Games", "Open-world racing Mexico.", 59.99, Genre.SPORTS, LocalDate.of(2021, 11, 9), "/images/g23_cover.png");
                g23.setPopularityScore(92);
                g23.addScreenshot("/images/g23_ss1.png");
                g23.addScreenshot("/images/g23_ss2.png");
                g23.addScreenshot("/images/g23_ss3.png");
                g23.addScreenshot("/images/g23_ss4.png");
                g23.addScreenshot("/images/g23_ss5.png");
                g23.addScreenshot("/images/g23_ss6.png");
                repo.save(g23);

                Game g24 = new Game("g24", "Gran Turismo 7", "Polyphony Digital", "Racing simulation pinnacle.", 69.99, Genre.SPORTS, LocalDate.of(2022, 3, 4), "/images/g24_cover.png");
                g24.setPopularityScore(90);
                g24.addScreenshot("/images/g24_ss1.png");
                g24.addScreenshot("/images/g24_ss2.png");
                g24.addScreenshot("/images/g24_ss3.png");
                repo.save(g24);

                // === RPG (3) ===
                Game g25 = new Game("g25", "Cyberpunk 2077", "CD PROJEKT RED", "Dystopian Night City RPG.", 39.99, Genre.RPG, LocalDate.of(2020, 12, 10), "/images/g25_cover.png");
                g25.setPopularityScore(93);
                g25.addScreenshot("/images/g25_ss1.png");
                g25.addScreenshot("/images/g25_ss2.png");
                g25.addScreenshot("/images/g25_ss3.png");
                g25.addScreenshot("/images/g25_ss4.png");
                repo.save(g25);

                Game g26 = new Game("g26", "The Elder Scrolls V: Skyrim", "Bethesda", "Fantasy RPG classic.", 39.99, Genre.RPG, LocalDate.of(2011, 11, 11), "/images/g26_cover.png");
                g26.setPopularityScore(97);
                g26.addScreenshot("/images/g26_ss1.png");
                g26.addScreenshot("/images/g26_ss2.png");
                g26.addScreenshot("/images/g26_ss3.png");
                repo.save(g26);

                Game g27 = new Game("g27", "Divinity: Original Sin 2", "Larian Studios", "Deep tactical RPG.", 44.99, Genre.RPG, LocalDate.of(2017, 9, 14), "/images/g27_cover.png");
                g27.setPopularityScore(93);
                g27.addScreenshot("/images/g27_ss1.png");
                g27.addScreenshot("/images/g27_ss2.png");
                g27.addScreenshot("/images/g27_ss3.png");
                repo.save(g27);

                // === STRATEGY (3) ===
                Game g28 = new Game("g28", "Civilization VI", "Firaxis Games", "Build an empire.", 59.99, Genre.STRATEGY, LocalDate.of(2016, 10, 21), "/images/g28_cover.png");
                g28.setPopularityScore(91);
                g28.addScreenshot("/images/g28_ss1.png");
                g28.addScreenshot("/images/g28_ss2.png");
                g28.addScreenshot("/images/g28_ss3.png");
                repo.save(g28);

                Game g29 = new Game("g29", "XCOM 2", "Firaxis Games", "Tactical alien defense.", 39.99, Genre.STRATEGY, LocalDate.of(2016, 2, 5), "/images/g29_cover.png");
                g29.setPopularityScore(90);
                g29.addScreenshot("/images/g29_ss1.png");
                g29.addScreenshot("/images/g29_ss2.png");
                g29.addScreenshot("/images/g29_ss3.png");
                repo.save(g29);

                Game g30 = new Game("g30", "League of Legends", "Riot Games", "Most popular MOBA.", 0.00, Genre.STRATEGY, LocalDate.of(2010, 10, 27), "/images/g30_cover.png");
                g30.setPopularityScore(98);
                g30.addScreenshot("/images/g30_ss1.png");
                g30.addScreenshot("/images/g30_ss2.png");
                g30.addScreenshot("/images/g30_ss3.png");
                repo.save(g30);

                // === SIMULATION (3) ===
                Game g31 = new Game("g31", "Factorio", "Wube Software", "Factory automation.", 35.00, Genre.SIMULATION, LocalDate.of(2020, 8, 14), "/images/g31_cover.png");
                g31.setPopularityScore(92);
                g31.addScreenshot("/images/g31_ss1.png");
                g31.addScreenshot("/images/g31_ss2.png");
                g31.addScreenshot("/images/g31_ss3.png");
                repo.save(g31);

                Game g32 = new Game("g32", "Cities: Skylines", "Colossal Order", "City management.", 29.99, Genre.SIMULATION, LocalDate.of(2015, 3, 10), "/images/g32_cover.png");
                g32.setPopularityScore(90);
                g32.addScreenshot("/images/g32_ss1.png");
                g32.addScreenshot("/images/g32_ss2.png");
                g32.addScreenshot("/images/g32_ss3.png");
                g32.addScreenshot("/images/g32_ss4.png");
                g32.addScreenshot("/images/g32_ss5.png");
                g32.addScreenshot("/images/g32_ss6.png");
                g32.addScreenshot("/images/g32_ss7.png");
                repo.save(g32);

                Game g33 = new Game("g33", "RimWorld", "Ludeon Studios", "Sci-fi colony simulator.", 34.99, Genre.SIMULATION, LocalDate.of(2018, 10, 17), "/images/g33_cover.png");
                g33.setPopularityScore(91);
                g33.addScreenshot("/images/g33_ss1.png");
                g33.addScreenshot("/images/g33_ss2.png");
                g33.addScreenshot("/images/g33_ss3.png");
                repo.save(g33);

                // === ADVENTURE & CO-OP (3) ===
                Game g34 = new Game("g34", "It Takes Two", "Hazelight Studios", "Co-op relationship adventure.", 39.99, Genre.ADVENTURE, LocalDate.of(2021, 3, 26), "/images/g34_cover.png");
                g34.setPopularityScore(92);
                g34.addScreenshot("/images/g34_ss1.png");
                g34.addScreenshot("/images/g34_ss2.png");
                g34.addScreenshot("/images/g34_ss3.png");
                g34.addScreenshot("/images/g34_ss4.png");
                g34.addScreenshot("/images/g34_ss5.png");
                repo.save(g34);

                Game g35 = new Game("g35", "Uncharted 4", "Naughty Dog", "Treasure hunting finale.", 39.99, Genre.ADVENTURE, LocalDate.of(2016, 5, 10), "/images/g35_cover.png");
                g35.setPopularityScore(93);
                g35.addScreenshot("/images/g35_ss1.png");
                g35.addScreenshot("/images/g35_ss2.png");
                g35.addScreenshot("/images/g35_ss3.png");
                g35.addScreenshot("/images/g35_ss4.png");
                g35.addScreenshot("/images/g35_ss5.png");
                repo.save(g35);

                Game g36 = new Game("g36", "Ori and the Will of the Wisps", "Moon Studios", "Stunning sequel.", 29.99, Genre.ADVENTURE, LocalDate.of(2020, 3, 11), "/images/g36_cover.png");
                g36.setPopularityScore(91);
                g36.addScreenshot("/images/g36_ss1.png");
                g36.addScreenshot("/images/g36_ss2.png");
                g36.addScreenshot("/images/g36_ss3.png");
                repo.save(g36);

                // === UNIQUE EXPERIENCES (3) ===
                Game g37 = new Game("g37", "The Witness", "Thekla Inc", "Puzzle game on mysterious island.", 39.99, Genre.PUZZLE, LocalDate.of(2016, 1, 26), "/images/g37_cover.png");
                g37.setPopularityScore(85);
                g37.addScreenshot("/images/g37_ss1.png");
                g37.addScreenshot("/images/g37_ss2.png");
                g37.addScreenshot("/images/g37_ss3.png");
                g37.addScreenshot("/images/g37_ss4.png");
                g37.addScreenshot("/images/g37_ss5.png");
                g37.addScreenshot("/images/g37_ss6.png");
                repo.save(g37);

                Game g38 = new Game("g38", "Inside", "Playdead", "Dark atmospheric puzzle-platformer.", 19.99, Genre.PUZZLE, LocalDate.of(2016, 6, 29), "/images/g38_cover.png");
                g38.setPopularityScore(89);
                g38.addScreenshot("/images/g38_ss1.png");
                g38.addScreenshot("/images/g38_ss2.png");
                g38.addScreenshot("/images/g38_ss3.png");
                g38.addScreenshot("/images/g38_ss4.png");
                g38.addScreenshot("/images/g38_ss5.png");
                g38.addScreenshot("/images/g38_ss6.png");
                repo.save(g38);

                Game g39 = new Game("g39", "Ori and the Blind Forest", "Moon Studios", "Emotional platformer.", 19.99, Genre.ADVENTURE, LocalDate.of(2015, 3, 11), "/images/g39_cover.png");
                g39.setPopularityScore(90);
                g39.addScreenshot("/images/g39_ss1.png");
                g39.addScreenshot("/images/g39_ss2.png");
                g39.addScreenshot("/images/g39_ss3.png");
                g39.addScreenshot("/images/g39_ss4.png");
                g39.addScreenshot("/images/g39_ss5.png");
                repo.save(g39);

                // === MODERN CLASSICS (2) ===
                Game g40 = new Game("g40", "Hitman 3", "IO Interactive", "Assassination sandbox.", 59.99, Genre.ACTION, LocalDate.of(2021, 1, 20), "/images/g40_cover.png");
                g40.setPopularityScore(88);
                g40.addScreenshot("/images/g40_ss1.png");
                g40.addScreenshot("/images/g40_ss2.png");
                g40.addScreenshot("/images/g40_ss3.png");
                repo.save(g40);

                Game g41 = new Game("g41", "Dishonored 2", "Arkane Studios", "Stealth with supernatural powers.", 39.99, Genre.ACTION, LocalDate.of(2016, 11, 11), "/images/g41_cover.png");
                g41.setPopularityScore(87);
                g41.addScreenshot("/images/g41_ss1.png");
                g41.addScreenshot("/images/g41_ss2.png");
                g41.addScreenshot("/images/g41_ss3.png");
                g41.addScreenshot("/images/g41_ss4.png");
                repo.save(g41);

                // === COMPETITIVE & INDIE MIX (2) ===
                Game g42 = new Game("g42", "Slay the Spire", "MegaCrit", "Deck-building roguelike.", 24.99, Genre.INDIE, LocalDate.of(2019, 1, 23), "/images/g42_cover.png");
                g42.setPopularityScore(89);
                g42.addScreenshot("/images/g42_ss1.png");
                g42.addScreenshot("/images/g42_ss2.png");
                g42.addScreenshot("/images/g42_ss3.png");
                repo.save(g42);

                Game g43 = new Game("g43", "Lethal Company", "Zeekerss", "Co-op horror scavenging.", 9.99, Genre.HORROR, LocalDate.of(2023, 10, 23), "/images/g43_cover.png");
                g43.setPopularityScore(95);
                g43.addScreenshot("/images/g43_ss1.png");
                g43.addScreenshot("/images/g43_ss2.png");
                g43.addScreenshot("/images/g43_ss3.png");
                g43.addScreenshot("/images/g43_ss4.png");
                g43.addScreenshot("/images/g43_ss5.png");
                repo.save(g43);

                Game g44 = new Game("g44", "Grand Theft Auto V", "Rockstar Games", "Iconic open-world crime saga.", 29.99, Genre.ACTION, LocalDate.of(2013, 9, 17), "/images/g44_cover.png");
                g44.setPopularityScore(99);
                g44.addScreenshot("/images/g44_ss1.png");
                g44.addScreenshot("/images/g44_ss2.png");
                g44.addScreenshot("/images/g44_ss3.png");
                g44.addScreenshot("/images/g44_ss4.png");
                g44.addScreenshot("/images/g44_ss5.png");
                g44.addScreenshot("/images/g44_ss6.png");
                repo.save(g44);

                Game g45 = new Game("g45", "Elden Ring", "FromSoftware", "Open-world souls-like masterpiece.", 59.99, Genre.RPG, LocalDate.of(2022, 2, 25), "/images/g45_cover.png");
                g45.setPopularityScore(98);
                g45.addScreenshot("/images/g45_ss1.png");
                g45.addScreenshot("/images/g45_ss2.png");
                g45.addScreenshot("/images/g45_ss3.png");
                g45.addScreenshot("/images/g45_ss4.png");
                g45.addScreenshot("/images/g45_ss5.png");
                g45.addScreenshot("/images/g45_ss6.png");
                repo.save(g45);

// g46: Spider-Man 2
                Game g46 = new Game("g46", "Spider-Man 2", "Insomniac Games", "Epic superhero adventure.", 69.99, Genre.ACTION, LocalDate.of(2023, 10, 20), "/images/g46_cover.png");
                g46.setPopularityScore(96);
                g46.addScreenshot("/images/g46_ss1.png");
                g46.addScreenshot("/images/g46_ss2.png");
                g46.addScreenshot("/images/g46_ss3.png");
                g46.addScreenshot("/images/g46_ss4.png");
                repo.save(g46);

// g47: Bloodborne
                Game g47 = new Game("g47", "Bloodborne", "FromSoftware", "Gothic horror souls-like.", 19.99, Genre.RPG, LocalDate.of(2015, 3, 24), "/images/g47_cover.png");
                g47.setPopularityScore(95);
                g47.addScreenshot("/images/g47_ss1.png");
                g47.addScreenshot("/images/g47_ss2.png");
                g47.addScreenshot("/images/g47_ss3.png");
                repo.save(g47);

// g48: Dark Souls III
                Game g48 = new Game("g48", "Dark Souls III", "FromSoftware", "Challenging gothic action RPG.", 39.99, Genre.RPG, LocalDate.of(2016, 4, 12), "/images/g48_cover.png");
                g48.setPopularityScore(94);
                g48.addScreenshot("/images/g48_ss1.png");
                g48.addScreenshot("/images/g48_ss2.png");
                g48.addScreenshot("/images/g48_ss3.png");
                repo.save(g48);

// g49: Sekiro: Shadows Die Twice
                Game g49 = new Game("g49", "Sekiro: Shadows Die Twice", "FromSoftware", "Intense samurai action.", 59.99, Genre.ACTION, LocalDate.of(2019, 3, 22), "/images/g49_cover.png");
                g49.setPopularityScore(96);
                g49.addScreenshot("/images/g49_ss1.png");
                g49.addScreenshot("/images/g49_ss2.png");
                g49.addScreenshot("/images/g49_ss3.png");
                g49.addScreenshot("/images/g49_ss4.png");
                g49.addScreenshot("/images/g49_ss5.png");
                g49.addScreenshot("/images/g49_ss6.png");
                repo.save(g49);

// g50: Horizon Forbidden West
                Game g50 = new Game("g50", "Horizon Forbidden West", "Guerrilla Games", "Aloy's epic sequel.", 69.99, Genre.ADVENTURE, LocalDate.of(2022, 2, 18), "/images/g50_cover.png");
                g50.setPopularityScore(91);
                g50.addScreenshot("/images/g50_ss1.png");
                g50.addScreenshot("/images/g50_ss2.png");
                g50.addScreenshot("/images/g50_ss3.png");
                g50.addScreenshot("/images/g50_ss4.png");
                g50.addScreenshot("/images/g50_ss5.png");
                repo.save(g50);

// g51: Final Fantasy XIV
                Game g51 = new Game("g51", "Final Fantasy XIV", "Square Enix", "Ultimate MMORPG.", 19.99, Genre.RPG, LocalDate.of(2013, 8, 27), "/images/g51_cover.png");
                g51.setPopularityScore(92);
                g51.addScreenshot("/images/g51_ss1.png");
                g51.addScreenshot("/images/g51_ss2.png");
                g51.addScreenshot("/images/g51_ss3.png");
                repo.save(g51);

// g52: Monster Hunter: World
                Game g52 = new Game("g52", "Monster Hunter: World", "Capcom", "Hunt massive monsters.", 29.99, Genre.RPG, LocalDate.of(2018, 8, 9), "/images/g52_cover.png");
                g52.setPopularityScore(90);
                g52.addScreenshot("/images/g52_ss1.png");
                g52.addScreenshot("/images/g52_ss2.png");
                g52.addScreenshot("/images/g52_ss3.png");
                repo.save(g52);

// g53: Death Stranding
                Game g53 = new Game("g53", "Death Stranding", "Kojima Productions", "Unique Kojima creation.", 39.99, Genre.ACTION, LocalDate.of(2019, 11, 8), "/images/g53_cover.png");
                g53.setPopularityScore(88);
                g53.addScreenshot("/images/g53_ss1.png");
                g53.addScreenshot("/images/g53_ss2.png");
                g53.addScreenshot("/images/g53_ss3.png");
                g53.addScreenshot("/images/g53_ss4.png");
                g53.addScreenshot("/images/g53_ss5.png");
                repo.save(g53);

// g54: Valorant
                Game g54 = new Game("g54", "Valorant", "Riot Games", "Tactical 5v5 shooter.", 0.00, Genre.ACTION, LocalDate.of(2020, 6, 2), "/images/g54_cover.png");
                g54.setPopularityScore(94);
                g54.addScreenshot("/images/g54_ss1.png");
                g54.addScreenshot("/images/g54_ss2.png");
                g54.addScreenshot("/images/g54_ss3.png");
                g54.addScreenshot("/images/g54_ss4.png");
                g54.addScreenshot("/images/g54_ss5.png");
                repo.save(g54);

// g55: Apex Legends
                Game g55 = new Game("g55", "Apex Legends", "Respawn", "Battle royale with legends.", 0.00, Genre.ACTION, LocalDate.of(2019, 2, 4), "/images/g55_cover.png");
                g55.setPopularityScore(92);
                g55.addScreenshot("/images/g55_ss1.png");
                g55.addScreenshot("/images/g55_ss2.png");
                g55.addScreenshot("/images/g55_ss3.png");
                repo.save(g55);

// g56: Overwatch 2
                Game g56 = new Game("g56", "Overwatch 2", "Blizzard", "Team-based hero shooter.", 0.00, Genre.ACTION, LocalDate.of(2022, 10, 4), "/images/g56_cover.png");
                g56.setPopularityScore(88);
                g56.addScreenshot("/images/g56_ss1.png");
                g56.addScreenshot("/images/g56_ss2.png");
                g56.addScreenshot("/images/g56_ss3.png");
                g56.addScreenshot("/images/g56_ss4.png");
                repo.save(g56);

// g57: Terraria
                Game g57 = new Game("g57", "Terraria", "Re-Logic", "2D sandbox adventure.", 9.99, Genre.ADVENTURE, LocalDate.of(2011, 5, 16), "/images/g57_cover.png");
                g57.setPopularityScore(97);
                g57.addScreenshot("/images/g57_ss1.png");
                g57.addScreenshot("/images/g57_ss2.png");
                g57.addScreenshot("/images/g57_ss3.png");
                repo.save(g57);

// g58: EA Sports FC 26 (Replaces FC 24)
                Game g58 = new Game("g58", "EA Sports FC 26", "EA Sports", "The future of football simulation.", 69.99, Genre.SPORTS, LocalDate.of(2025, 9, 26), "/images/g58_cover.png");
                g58.setPopularityScore(90);
                g58.addScreenshot("/images/g58_ss1.png");
                g58.addScreenshot("/images/g58_ss2.png");
                g58.addScreenshot("/images/g58_ss3.png");
                g58.addScreenshot("/images/g58_ss4.png");
                repo.save(g58);

// g59: NBA 2K24
                Game g59 = new Game("g59", "NBA 2K24", "Visual Concepts", "Basketball simulation.", 69.99, Genre.SPORTS, LocalDate.of(2023, 9, 8), "/images/g59_cover.png");
                g59.setPopularityScore(80);
                g59.addScreenshot("/images/g59_ss1.png");
                g59.addScreenshot("/images/g59_ss2.png");
                g59.addScreenshot("/images/g59_ss3.png");
                g59.addScreenshot("/images/g59_ss4.png");
                g59.addScreenshot("/images/g59_ss5.png");
                repo.save(g59);

// g60: F1 23
                Game g60 = new Game("g60", "F1 23", "Codemasters", "Formula 1 racing.", 69.99, Genre.SPORTS, LocalDate.of(2023, 6, 16), "/images/g60_cover.png");
                g60.setPopularityScore(89);
                g60.addScreenshot("/images/g60_ss1.png");
                g60.addScreenshot("/images/g60_ss2.png");
                g60.addScreenshot("/images/g60_ss3.png");
                repo.save(g60);

// g61: The Sims 4
                Game g61 = new Game("g61", "The Sims 4", "Maxis", "Life simulation.", 0.00, Genre.SIMULATION, LocalDate.of(2014, 9, 2), "/images/g61_cover.png");
                g61.setPopularityScore(91);
                g61.addScreenshot("/images/g61_ss1.png");
                g61.addScreenshot("/images/g61_ss2.png");
                g61.addScreenshot("/images/g61_ss3.png");
                repo.save(g61);

// g62: A Way Out
                Game g62 = new Game("g62", "A Way Out", "Hazelight Studios", "Co-op prison break.", 29.99, Genre.ADVENTURE, LocalDate.of(2018, 3, 23), "/images/g62_cover.png");
                g62.setPopularityScore(90);
                g62.addScreenshot("/images/g62_ss1.png");
                g62.addScreenshot("/images/g62_ss2.png");
                g62.addScreenshot("/images/g62_ss3.png");
                repo.save(g62);

// g63: Ratchet & Clank: Rift Apart
                Game g63 = new Game("g63", "Ratchet & Clank: Rift Apart", "Insomniac Games", "Dimension-hopping.", 69.99, Genre.ACTION, LocalDate.of(2021, 6, 11), "/images/g63_cover.png");
                g63.setPopularityScore(93);
                g63.addScreenshot("/images/g63_ss1.png");
                g63.addScreenshot("/images/g63_ss2.png");
                g63.addScreenshot("/images/g63_ss3.png");
                repo.save(g63);

// g64: Animal Crossing: New Horizons
                Game g64 = new Game("g64", "Animal Crossing: New Horizons", "Nintendo", "Island life sim.", 59.99, Genre.SIMULATION, LocalDate.of(2020, 3, 20), "/images/g64_cover.png");
                g64.setPopularityScore(96);
                g64.addScreenshot("/images/g64_ss1.png");
                g64.addScreenshot("/images/g64_ss2.png");
                g64.addScreenshot("/images/g64_ss3.png");
                repo.save(g64);

// g65: No Man's Sky
                Game g65 = new Game("g65", "No Man's Sky", "Hello Games", "Infinite procedural universe.", 59.99, Genre.ADVENTURE, LocalDate.of(2016, 8, 9), "/images/g65_cover.png");
                g65.setPopularityScore(92);
                g65.addScreenshot("/images/g65_ss1.png");
                g65.addScreenshot("/images/g65_ss2.png");
                g65.addScreenshot("/images/g65_ss3.png");
                g65.addScreenshot("/images/g65_ss4.png");
                g65.addScreenshot("/images/g65_ss5.png");
                repo.save(g65);

// g66: Deathloop
                Game g66 = new Game("g66", "Deathloop", "Arkane Studios", "Time-loop FPS.", 59.99, Genre.ACTION, LocalDate.of(2021, 9, 14), "/images/g66_cover.png");
                g66.setPopularityScore(88);
                g66.addScreenshot("/images/g66_ss1.png");
                g66.addScreenshot("/images/g66_ss2.png");
                g66.addScreenshot("/images/g66_ss3.png");
                repo.save(g66);

// g67: Far Cry 3
                Game g67 = new Game("g67", "Far Cry 3", "Ubisoft", "Island survival shooter.", 29.99, Genre.ACTION, LocalDate.of(2012, 11, 29), "/images/g67_cover.png");
                g67.setPopularityScore(94);
                g67.addScreenshot("/images/g67_ss1.png");
                g67.addScreenshot("/images/g67_ss2.png");
                g67.addScreenshot("/images/g67_ss3.png");
                repo.save(g67);

// g68: Assassin's Creed Valhalla
                Game g68 = new Game("g68", "Assassin's Creed Valhalla", "Ubisoft", "Viking saga.", 59.99, Genre.ACTION, LocalDate.of(2020, 11, 10), "/images/g68_cover.png");
                g68.setPopularityScore(89);
                g68.addScreenshot("/images/g68_ss1.png");
                g68.addScreenshot("/images/g68_ss2.png");
                g68.addScreenshot("/images/g68_ss3.png");
                repo.save(g68);

// g69: Palworld
                Game g69 = new Game("g69", "Palworld", "Pocketpair", "Creature collecting meets survival.", 29.99, Genre.ADVENTURE, LocalDate.of(2024, 1, 19), "/images/g69_cover.png");
                g69.setPopularityScore(95);
                g69.addScreenshot("/images/g69_ss1.png");
                g69.addScreenshot("/images/g69_ss2.png");
                g69.addScreenshot("/images/g69_ss3.png");
                g69.addScreenshot("/images/g69_ss4.png");
                g69.addScreenshot("/images/g69_ss5.png");
                g69.addScreenshot("/images/g69_ss6.png");
                repo.save(g69);

// g70: Watch Dogs 2
                Game g70 = new Game("g70", "Watch Dogs 2", "Ubisoft Montreal", "Open-world hacker adventure in San Francisco.", 49.99, Genre.ACTION, LocalDate.of(2016, 11, 15), "/images/g70_cover.png");
                g70.setPopularityScore(88);
                g70.addScreenshot("/images/g70_ss1.png");
                g70.addScreenshot("/images/g70_ss2.png");
                g70.addScreenshot("/images/g70_ss3.png");
                repo.save(g70);

// g71: Watch Dogs: Legion
                Game g71 = new Game("g71", "Watch Dogs: Legion", "Ubisoft Toronto", "Recruit anyone to the resistance in dystopian London.", 59.99, Genre.ACTION, LocalDate.of(2020, 10, 29), "/images/g71_cover.png");
                g71.setPopularityScore(85);
                g71.addScreenshot("/images/g71_ss1.png");
                g71.addScreenshot("/images/g71_ss2.png");
                g71.addScreenshot("/images/g71_ss3.png");
                repo.save(g71);

// g72: Far Cry 5
                Game g72 = new Game("g72", "Far Cry 5", "Ubisoft Montreal", "Battle a doomsday cult in rural Montana.", 59.99, Genre.ACTION, LocalDate.of(2018, 3, 27), "/images/g72_cover.png");
                g72.setPopularityScore(90);
                g72.addScreenshot("/images/g72_ss1.png");
                g72.addScreenshot("/images/g72_ss2.png");
                g72.addScreenshot("/images/g72_ss3.png");
                g72.addScreenshot("/images/g72_ss4.png");
                g72.addScreenshot("/images/g72_ss5.png");
                g72.addScreenshot("/images/g72_ss6.png");
                g72.addScreenshot("/images/g72_ss7.png");
                g72.addScreenshot("/images/g72_ss8.png");
                g72.addScreenshot("/images/g72_ss9.png");
                g72.addScreenshot("/images/g72_ss10.png");
                repo.save(g72);

// g73: The Last of Us Part I
                Game g73 = new Game("g73", "The Last of Us Part I", "Naughty Dog", "Emotional post-apocalyptic journey across the US.", 69.99, Genre.ADVENTURE, LocalDate.of(2022, 9, 2), "/images/g73_cover.png");
                g73.setPopularityScore(97);
                g73.addScreenshot("/images/g73_ss1.png");
                g73.addScreenshot("/images/g73_ss2.png");
                g73.addScreenshot("/images/g73_ss3.png");
                g73.addScreenshot("/images/g73_ss4.png");
                g73.addScreenshot("/images/g73_ss5.png");
                g73.addScreenshot("/images/g73_ss6.png");
                g73.addScreenshot("/images/g73_ss7.png");
                repo.save(g73);

// g74: Call of Duty: Modern Warfare
                Game g74 = new Game("g74", "Call of Duty: Modern Warfare", "Infinity Ward", "Visceral and gritty modern warfare reboot.", 59.99, Genre.ACTION, LocalDate.of(2019, 10, 25), "/images/g74_cover.png");
                g74.setPopularityScore(95);
                g74.addScreenshot("/images/g74_ss1.png");
                g74.addScreenshot("/images/g74_ss2.png");
                g74.addScreenshot("/images/g74_ss3.png");
                g74.addScreenshot("/images/g74_ss4.png");
                g74.addScreenshot("/images/g74_ss5.png");
                repo.save(g74);
            }
        };
    }
}









