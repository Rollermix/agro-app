import { definePreset } from "@primeuix/themes";
import Aura from "@primeuix/themes/aura";
const PolePreset = definePreset(Aura, {
    semantic: {
        primary: {
            color: "light-dark({primary.600}, {primary.400})",
            hoverColor: "light-dark({primary.700}, {primary.300})",
            activeColor: "light-dark({primary.800}, {primary.200})",
        },
        surface: {
            0: "#ffffff",
            50: "{stone.50}",
            100: "{stone.100}",
            200: "{stone.200}",
            300: "{stone.300}",
            400: "{stone.400}",
            500: "{stone.500}",
            600: "{stone.600}",
            700: "{stone.700}",
            800: "{stone.800}",
            900: "{stone.900}",
            950: "{stone.950}",
        },
    },
});
export default PolePreset;