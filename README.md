# Android Project 7 - *CYOAPI Part 3: Beautified*

Submitted by: **Kenny Benton Jr.**

**Random Pets Beautified** is an app that fetches 20 random dog images from the Dog CEO API and displays each one with its breed name in a styled RecyclerView, using a custom downloadable font, a custom theme, and full dark mode support.

Time spent: **2.5** hours spent in total

## Required Features

The following **required** functionality is completed:

- [x] **App contains a RecyclerView that displays a list of scrollable data**
- [x] **App displays at least two (2) pieces of data for each RecyclerView item** (dog image + breed name)
- [x] **Use a downloadable font with custom color and size** (Fredoka from Google Fonts)
- [x] **Modify the theme of the app in `themes.xml`**
- [x] **Define and apply at least one style in either `themes.xml` or a new file `styles.xml`** (PetBreedText)

## Optional Features

The following **optional** features are implemented:

- [x] Update the night theme to use different versions of styles when in dark mode (different background, text color, size, and italic style)
- [x] Use different drawables when in dark mode (`drawable-night/item_background.xml`)

## Video Walkthrough

Here's a walkthrough of implemented features:

[Video Walkthrough](https://drive.google.com/file/d/1RBSeOEe_7w4epArVFsjoCIRIXI_JQn2R/view?usp=sharing)

## Notes

The Dog CEO API only returns image URLs, so to get a second piece of data for each item I pulled the breed name out of each URL (for example, "/breeds/terrier-wheaten/" becomes "Wheaten Terrier"). Setting up the night-mode drawable also took a second try, since the resource dialog defaulted to "Not Night" instead of "Night."

## License

    Copyright 2026 Kenny Benton Jr.

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

        http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
