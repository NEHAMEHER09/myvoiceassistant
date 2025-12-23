package com.voiceassistant;

import com.sun.speech.freetts.Voice;
import com.sun.speech.freetts.VoiceManager;

public class VoiceAssistant {
    private Voice voice;
    private static final String VOICE_NAME = "kevin16";

    public VoiceAssistant() {
        System.setProperty("freetts.voices", "com.sun.speech.freetts.en.us.cmu_us_kal.KevinVoiceDirectory");
        VoiceManager voiceManager = VoiceManager.getInstance();
        voice = voiceManager.getVoice(VOICE_NAME);
        
        if (voice != null) {
            voice.allocate();
        } else {
            System.err.println("Cannot find voice: " + VOICE_NAME);
            System.err.println("Using default voice instead...");
            Voice[] voices = voiceManager.getVoices();
            if (voices.length > 0) {
                voice = voices[0];
                voice.allocate();
            }
        }
    }

    public void speak(String text) {
        if (voice != null) {
            System.out.println("Assistant: " + text);
            voice.speak(text);
        } else {
            System.err.println("Voice not initialized. Text: " + text);
        }
    }

    public String processCommand(String command) {
        command = command.toLowerCase().trim();

        if (command.contains("hello") || command.contains("hi")) {
            return "Hello! How can I assist you today?";
        } else if (command.contains("how are you")) {
            return "I'm doing great! Thank you for asking. How can I help you?";
        } else if (command.contains("time")) {
            java.time.LocalTime currentTime = java.time.LocalTime.now();
            return "The current time is " + currentTime.getHour() + " hours and " + currentTime.getMinute() + " minutes.";
        } else if (command.contains("date")) {
            java.time.LocalDate currentDate = java.time.LocalDate.now();
            return "Today's date is " + currentDate.getMonth() + " " + currentDate.getDayOfMonth() + ", " + currentDate.getYear();
        } else if (command.contains("your name")) {
            return "I am your Java Voice Assistant. You can call me noorjahan";
        } else if (command.contains("thank")) {
            return "You're welcome! Is there anything else I can help you with?";
        } else if (command.contains("bye") || command.contains("exit") || command.contains("quit")) {
            return "Goodbye! Have a great day!";
        } else if (command.contains("help")) {
            return "I can help you with various commands like: asking for the time, date, greetings, and more. Just type your question!";
        }  else if (command.contains("open website")) {
        openWebsite("https://www.google.com");   // default site
        return "Opening the website for you.";
        }
        

    // Custom websites: open google / open youtube / open facebook
    else if (command.startsWith("open ")) {
        String site = command.replace("open ", "").trim();

        // If no protocol provided, add it
        if (!site.startsWith("http")) {
            site = "https://www." + site + ".com";
        }

        openWebsite(site);
        return "Opening " + site;
    }

        else {
            return "I heard you say: " + command + ". I'm still learning and may not understand everything yet.";
        }
    }public  void openWebsite(String url) {
    try {
        java.awt.Desktop.getDesktop().browse(new java.net.URI(url));
    } catch (Exception e) {
        speak("I couldn't open the website.");
    }
}



    public void shutdown() {
        if (voice != null) {
            voice.deallocate();
        }
    }
}