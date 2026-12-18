import type {Metadata} from "next";
import {Geist, Geist_Mono} from "next/font/google";
import "./globals.css";
import Providers from "./providers";

const geistSans = Geist({
    variable: "--font-geist-sans",
    subsets: ["latin", "latin-ext"],
});

const geistMono = Geist_Mono({
    variable: "--font-geist-mono",
    subsets: ["latin", "latin-ext"],
});

export const metadata: Metadata = {
    title: "To jest centrum rolnictwa",
    description: "Tu znajdziesz wszystko",
};

export default function RootLayout({children}: LayoutProps<"/">) {
    return (
        <html
            lang="pl"
            className={`${geistSans.variable} ${geistMono.variable} h-full antialiased`}
        >
            <body className="min-h-full flex flex-col font-sans">
              <Providers>
                {children}
              </Providers>
            </body>
        </html>
    );
}
