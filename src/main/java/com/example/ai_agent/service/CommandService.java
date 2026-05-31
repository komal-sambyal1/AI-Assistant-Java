package com.example.ai_agent.service;

import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class CommandService {

    public String executeCommand(String command) {

        command = command.toLowerCase().trim();

        try {

            // OPEN YOUTUBE
            if(command.contains("youtube")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://www.youtube.com"
                );

                return "Opening YouTube";
            }

            // OPEN GOOGLE
            else if(command.contains("google")
                    && !command.startsWith("search")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://www.google.com"
                );

                return "Opening Google";
            }

            // OPEN GMAIL
            else if(command.contains("gmail")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://mail.google.com"
                );

                return "Opening Gmail";
            }

            // OPEN WHATSAPP
            else if(command.contains("whatsapp")) {

                Runtime.getRuntime().exec(
                        "cmd /c start whatsapp:"
                );

                return "Opening WhatsApp";
            }

            // OPEN LINKEDIN
            else if(command.contains("linkedin")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://www.linkedin.com"
                );

                return "Opening LinkedIn";
            }

            // OPEN CHATGPT
            else if(command.contains("chatgpt")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://chat.openai.com"
                );

                return "Opening ChatGPT";
            }

            // OPEN NETFLIX
            else if(command.contains("netflix")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://www.netflix.com"
                );

                return "Opening Netflix";
            }

            // OPEN INSTAGRAM
            else if(command.contains("instagram")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://www.instagram.com"
                );

                return "Opening Instagram";
            }

            // OPEN FACEBOOK
            else if(command.contains("facebook")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://www.facebook.com"
                );

                return "Opening Facebook";
            }

            // OPEN TWITTER / X
            else if(command.contains("twitter")
                    || command.contains("x")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://x.com"
                );

                return "Opening Twitter";
            }

            // OPEN GITHUB
            else if(command.contains("github")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://github.com"
                );

                return "Opening GitHub";
            }

            // OPEN STACK OVERFLOW
            else if(command.contains("stack overflow")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://stackoverflow.com"
                );

                return "Opening Stack Overflow";
            }

            // OPEN AMAZON
            else if(command.contains("amazon")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://www.amazon.in"
                );

                return "Opening Amazon";
            }

            // OPEN FLIPKART
            else if(command.contains("flipkart")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe https://www.flipkart.com"
                );

                return "Opening Flipkart";
            }

            // OPEN CHROME
            else if(command.contains("chrome")) {

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe"
                );

                return "Opening Chrome";
            }

            // OPEN VS CODE
            else if(command.contains("vs code")
                    || command.contains("vscode")) {

                Runtime.getRuntime().exec(
                        "C:\\Users\\ksamb\\AppData\\Local\\Programs\\Microsoft VS Code\\Code.exe"
                );

                return "Opening VS Code";
            }

            // OPEN SPOTIFY
            else if(command.contains("spotify")) {

                Runtime.getRuntime().exec(
                        "C:\\Users\\ksamb\\AppData\\Roaming\\Spotify\\Spotify.exe"
                );

                return "Opening Spotify";
            }

            // OPEN NOTEPAD
            else if(command.contains("notepad")) {

                Runtime.getRuntime().exec("notepad");

                return "Opening Notepad";
            }

            // OPEN CALCULATOR
            else if(command.contains("calculator")) {

                Runtime.getRuntime().exec("calc");

                return "Opening Calculator";
            }

            // OPEN PAINT
            else if(command.contains("paint")) {

                Runtime.getRuntime().exec("mspaint");

                return "Opening Paint";
            }

            // OPEN FILE EXPLORER
            else if(command.contains("file explorer")) {

                Runtime.getRuntime().exec("explorer");

                return "Opening File Explorer";
            }

            // OPEN COMMAND PROMPT
            else if(command.contains("cmd")
                    || command.contains("command prompt")) {

                Runtime.getRuntime().exec("cmd");

                return "Opening Command Prompt";
            }

            // OPEN CAMERA
            else if(command.contains("camera")) {

                Runtime.getRuntime().exec(
                        "cmd /c start microsoft.windows.camera:"
                );

                return "Opening Camera";
            }

            // OPEN DOWNLOADS
            else if(command.contains("downloads")) {

                Runtime.getRuntime().exec(
                        "explorer shell:Downloads"
                );

                return "Opening Downloads Folder";
            }

            // OPEN MUSIC FOLDER
            else if(command.contains("music folder")) {

                Runtime.getRuntime().exec(
                        "explorer shell:My Music"
                );

                return "Opening Music Folder";
            }

            // OPEN DOCUMENTS
            else if(command.contains("documents")) {

                Runtime.getRuntime().exec(
                        "explorer shell:Personal"
                );

                return "Opening Documents Folder";
            }

            // SEARCH GOOGLE
            else if(command.startsWith("search")) {

                String query = command
                        .replaceFirst("search", "")
                        .trim();

                String encodedQuery =
                        URLEncoder.encode(
                                query,
                                StandardCharsets.UTF_8
                        );

                Runtime.getRuntime().exec(
                        "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe "
                                + "https://www.google.com/search?q="
                                + encodedQuery
                );

                return "Searching Google for: " + query;
            }

            // UNKNOWN COMMAND
            else {

                return "Command not recognized";
            }

        }
        catch (Exception e) {

            e.printStackTrace();

            return "Error while executing command";
        }
    }
}