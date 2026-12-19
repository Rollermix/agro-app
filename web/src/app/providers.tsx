"use client"
import {PrimeReactProvider} from "primereact/config";
import React, {useState} from "react";
import { PrimeReactStyleSheet } from "@primereact/ui/stylesheet";
import {useServerInsertedHTML} from "next/navigation";
import PolePreset from "@/theme/polePreset";
import {QueryClient, QueryClientProvider} from "@tanstack/react-query";


export default function Providers({children}: { children: React.ReactNode }) {
    const [stylesheet] = useState(() => new PrimeReactStyleSheet());
    const [queryClient] = useState(() => new QueryClient());

    useServerInsertedHTML(() => {
        const styles = stylesheet.getAllElements();
        stylesheet.clear();
        return <>{styles}</>;
    });

    return (
        <PrimeReactProvider
            theme={{
                preset: PolePreset,
                options: {
                    darkModeSelector: ".dark",
                    cssLayer: {
                        name: "primeuix",
                        order: "primeui.base, theme, base, primeuix, components, utilities"
                    },
                },
            }}
            license={process.env.NEXT_PUBLIC_PRIMEUI_LICENSE}
            stylesheet={stylesheet}
        >
            <QueryClientProvider client={queryClient}>
                {children}
            </QueryClientProvider>
        </PrimeReactProvider>
    );
}