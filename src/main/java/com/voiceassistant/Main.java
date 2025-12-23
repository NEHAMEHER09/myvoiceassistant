package com.voiceassistant;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println("  Java Voice Assistant");
        System.out.println("=======================================");
        System.out.println("Initializing voice assistant...\n");

        VoiceAssistant assistant = new VoiceAssistant();
        Scanner scanner = new Scanner(System.in);

        assistant.speak("Hello! I am your Java Voice Assistant. How can I help you today?");
        
        System.out.println("\nType your commands below (type 'exit' or 'quit' to stop):");
        System.out.println("Try: 'hello', 'what time is it', 'what's the date', 'help'\n");

        boolean running = true;
        while (running) {
            System.out.print("You: ");
            String userInput = scanner.nextLine();

            if (userInput.trim().isEmpty()) {
                continue;
            }
            String normalized = userInput.trim().toLowerCase();

// --- OPEN DEFAULT WEBSITE ---
if (normalized.contains("open website")) {
    assistant.openWebsite("https://www.google.com");
    assistant.speak("Opening the website for you.");
    System.out.println();
    continue;
}

// --- OPEN CUSTOM WEBSITE ---
if (normalized.startsWith("open ")) {
    String site = normalized.replaceFirst("^open\\s+", "").trim();

    String url;
    if (site.startsWith("http://") || site.startsWith("https://") || site.contains(".")) {
        if (site.startsWith("http://") || site.startsWith("https://")) {
            url = site;
        } else {
            url = "https://" + site;
        }
    } else {
        url = "https://www." + site + ".com";
    }

    assistant.openWebsite(url);
    assistant.speak("Opening " + url);
    System.out.println();
    continue;
}


            String response = assistant.processCommand(userInput);
            
            assistant.speak(response);

            if (userInput.toLowerCase().contains("bye") || 
                userInput.toLowerCase().contains("exit") || 
                userInput.toLowerCase().contains("quit")) {
                running = false;
            }

            System.out.println();
        }

        assistant.shutdown();
        scanner.close();
        System.out.println("\nVoice Assistant terminated.");
    }
}