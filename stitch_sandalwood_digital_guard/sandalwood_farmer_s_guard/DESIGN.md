---
name: Sandalwood Farmer’s Guard
colors:
  surface: '#fff8f6'
  surface-dim: '#e0d8d6'
  surface-bright: '#fff8f6'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#faf2f0'
  surface-container: '#f4ecea'
  surface-container-high: '#efe6e4'
  surface-container-highest: '#e9e1df'
  on-surface: '#1e1b1a'
  on-surface-variant: '#504441'
  inverse-surface: '#33302e'
  inverse-on-surface: '#f7efed'
  outline: '#827470'
  outline-variant: '#d4c3be'
  surface-tint: '#77574d'
  primary: '#442a22'
  on-primary: '#ffffff'
  primary-container: '#5d4037'
  on-primary-container: '#d4ada1'
  inverse-primary: '#e7bdb1'
  secondary: '#006e1c'
  on-secondary: '#ffffff'
  secondary-container: '#91f78e'
  on-secondary-container: '#00731e'
  tertiary: '#352f2c'
  on-tertiary: '#ffffff'
  tertiary-container: '#4c4542'
  on-tertiary-container: '#bdb3af'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#ffdbd0'
  primary-fixed-dim: '#e7bdb1'
  on-primary-fixed: '#2c160e'
  on-primary-fixed-variant: '#5d4037'
  secondary-fixed: '#94f990'
  secondary-fixed-dim: '#78dc77'
  on-secondary-fixed: '#002204'
  on-secondary-fixed-variant: '#005313'
  tertiary-fixed: '#ece0dc'
  tertiary-fixed-dim: '#cfc4c0'
  on-tertiary-fixed: '#201a18'
  on-tertiary-fixed-variant: '#4c4542'
  background: '#fff8f6'
  on-background: '#1e1b1a'
  surface-variant: '#e9e1df'
typography:
  headline-xl:
    fontFamily: Manrope
    fontSize: 40px
    fontWeight: '700'
    lineHeight: 48px
    letterSpacing: -0.02em
  headline-lg:
    fontFamily: Manrope
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
  headline-md:
    fontFamily: Manrope
    fontSize: 24px
    fontWeight: '600'
    lineHeight: 32px
  body-lg:
    fontFamily: Manrope
    fontSize: 18px
    fontWeight: '400'
    lineHeight: 28px
  body-md:
    fontFamily: Manrope
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  label-lg:
    fontFamily: Manrope
    fontSize: 14px
    fontWeight: '600'
    lineHeight: 20px
    letterSpacing: 0.05em
  label-sm:
    fontFamily: Manrope
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  base: 8px
  xs: 4px
  sm: 12px
  md: 24px
  lg: 40px
  xl: 64px
  gutter: 16px
  margin: 20px
---

## Brand & Style
The brand personality for this design system is "The Vigilant Custodian"—combining the traditional wisdom of forestry with cutting-edge agricultural technology. It is designed to feel protective, premium, and inherently natural. The target audience includes sandalwood farmers and estate managers who require high-precision data presented in a manner that feels as grounded as the soil they work with.

The design style utilizes **Glassmorphism** to create a sense of depth and modernity without feeling "tech-heavy" or clinical. By using translucent layers over organic backgrounds, the UI maintains a connection to the environment. The aesthetic is clean and spacious, ensuring that even in high-stress security situations or bright outdoor conditions, the information remains the primary focus.

## Colors
The palette is rooted in the lifecycle of a sandalwood tree. The primary color is a **Rich Wood Brown**, used for core structural elements and primary actions to evoke stability. This is balanced by **Sandalwood Beiges and Creams** which serve as the base for glass surfaces, providing a warm, non-glare background for outdoor use.

For functional indicators, **Organic Greens** represent tree health and "all-clear" security statuses. To ensure farmer safety and crop protection, a high-visibility orange and deep red are reserved for critical alerts (e.g., unauthorized perimeter breach or irrigation failure). The default mode is Light to maximize legibility under sunlight, utilizing high-contrast text against soft, tinted backgrounds.

## Typography
This design system uses **Manrope** for its exceptional balance of modern geometric shapes and functional legibility. It is a versatile sans-serif that remains clear even at small sizes on low-resolution mobile screens. 

To cater to field use, font sizes are slightly larger than standard web increments. Headlines are bold and grounded to provide a clear information hierarchy, while labels utilize increased letter spacing and semi-bold weights to remain readable against the frosted glass backgrounds.

## Layout & Spacing
The layout follows a **fluid grid** model optimized for mobile-first field operations. A 4-column grid for mobile and 12-column for tablets ensures that data visualizations and security feeds are always prominent. 

A generous 8px base unit creates a rhythmic spacing system. Increased vertical margins (24px - 40px) between data cards prevent visual clutter, allowing farmers to focus on one metric at a time—such as soil moisture or perimeter sensor status. All touch targets are at least 48px in height to accommodate use while wearing gloves or in motion.

## Elevation & Depth
Depth is established through **Glassmorphism and Tonal Layering**. Unlike traditional shadow-heavy designs, this system uses semi-transparent surfaces with a 20px backdrop blur to "pull" the interface away from the background. 

1.  **Base Layer:** Solid cream or organic beige.
2.  **Surface Layer:** Translucent white (opacity 60-80%) with a subtle 1px inner border to simulate light catching the edge of glass.
3.  **Floating Elements:** Soft, highly diffused shadows (e.g., `box-shadow: 0 10px 30px rgba(93, 64, 55, 0.08)`) are used only for primary action buttons or critical alert modals to give them physical prominence.

## Shapes
The shape language is **Rounded**, reflecting the organic curves found in nature. A standard corner radius of 0.5rem (8px) is applied to input fields and small buttons. Larger cards and containers use a more pronounced 1.5rem (24px) radius to create a soft, friendly container for technical data. This curvature helps the "glass" panels feel like polished river stones rather than sharp industrial sheets.

## Components
- **Buttons:** Primary buttons are solid "Rich Wood Brown" with white text. Secondary buttons use the frosted glass effect with a brown border.
- **Data Cards:** These are the heart of the system. They use the glassmorphic style with a subtle gradient and include large-format typography for primary metrics (e.g., "pH 6.5").
- **Security Chips:** Pill-shaped indicators that use the Green/Orange/Red palette to show "Active," "Warning," or "Breach."
- **Input Fields:** Semi-transparent containers with a darker bottom-border to signify interactability.
- **Health Indicators:** Radial progress bars and sparkline graphs that use the organic green palette to show growth trends over time.
- **Tree Maps:** Contextual map overlays that use simple geometric icons to represent individual sandalwood saplings across the estate.