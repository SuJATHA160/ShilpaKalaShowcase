package com.shilpakala.app

object SculptureData {
    val sculptures = listOf(
        Sculpture(
            id = "SK001",
            name = "Ganesha in Hoysala Style",
            imageUrl = "drawable://sculpture01",
            price = "₹45,000",
            style = "Hoysala",
            description = "A masterpiece Ganesha idol carved in authentic Hoysala style with intricate detailing.",
            imageId = R.drawable.sculpture01,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Selecting finest granite from Hassan quarry", "https://picsum.photos/seed/g1s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Chiseling the basic Ganesha form", "https://picsum.photos/seed/g1s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Carving the trunk, modak and ornaments", "https://picsum.photos/seed/g1s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Final polishing and sanctification", "https://picsum.photos/seed/g1s4/400/300")
            ),
            heritageStory = "Ganesha sculptures in Hoysala style are known for their elaborate headdress and jewellery. The elephant god is depicted with four arms holding an axe, rope, modak and lotus. Master Shilpis of Shivarapatna have been carving these for over 800 years, passing the technique from father to son. Each Ganesha takes 3-4 weeks to complete and no two are identical."
        ),
        Sculpture(
            id = "SK002",
            name = "Dancing Shiva Nataraja",
            imageUrl = "drawable://sculpture02",
            price = "₹80,000",
            style = "Chola",
            description = "The cosmic dancer Shiva captured in eternal dance, carved in Chola tradition.",
            imageId = R.drawable.sculpture02,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Choosing black granite for Nataraja", "https://picsum.photos/seed/g2s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Creating the dancing posture outline", "https://picsum.photos/seed/g2s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Carving the ring of fire and 4 arms", "https://picsum.photos/seed/g2s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Polishing to mirror finish", "https://picsum.photos/seed/g2s4/400/300")
            ),
            heritageStory = "Nataraja is one of the most iconic forms of Shiva representing the cosmic dance of creation and destruction. The Chola style Nataraja is recognized worldwide as a symbol of Indian art. The figure stands on the demon of ignorance, surrounded by a ring of flames representing the cycle of time."
        ),
        Sculpture(
            id = "SK003",
            name = "Nandi Bull Sculpture",
            imageUrl = "drawable://sculpture03",
            price = "₹1,20,000",
            style = "Dravidian",
            description = "Majestic Nandi bull in seated position, guardian of Shiva temples.",
            imageId = R.drawable.sculpture03,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Large granite block selection for Nandi", "https://picsum.photos/seed/g3s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Carving the seated bull posture", "https://picsum.photos/seed/g3s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Adding bell, garlands and facial features", "https://picsum.photos/seed/g3s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Surface finishing and delivery", "https://picsum.photos/seed/g3s4/400/300")
            ),
            heritageStory = "Nandi is the sacred bull and gatekeeper of Shiva. Every Shiva temple has a Nandi facing the main shrine. The Dravidian style Nandi is depicted in a seated position with a calm expression, decorated with a bell around the neck and floral garlands."
        ),
        Sculpture(
            id = "SK004",
            name = "Vishnu Stone Carving",
            imageUrl = "drawable://sculpture04",
            price = "₹95,000",
            style = "Hoysala",
            description = "Lord Vishnu standing in Samabhanga pose with four divine attributes.",
            imageId = R.drawable.sculpture04,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Selecting tall granite slab for Vishnu", "https://picsum.photos/seed/g4s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Carving the standing figure outline", "https://picsum.photos/seed/g4s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Adding Shankha, Chakra, Gada and Padma", "https://picsum.photos/seed/g4s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Crown and jewellery detailing", "https://picsum.photos/seed/g4s4/400/300")
            ),
            heritageStory = "Vishnu is the preserver of the universe and is depicted holding four sacred objects — the conch shell, discus, mace and lotus. Hoysala Vishnu sculptures are distinguished by their elaborate kirita crowns and ornate jewellery carved in intricate detail."
        ),
        Sculpture(
            id = "SK005",
            name = "Temple Pillar Carving",
            imageUrl = "drawable://sculpture05",
            price = "₹60,000",
            style = "Hoysala",
            description = "Decorative temple pillar with multiple deity figures and geometric patterns.",
            imageId = R.drawable.sculpture05,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Selecting cylindrical granite column", "https://picsum.photos/seed/g5s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Marking the panel divisions", "https://picsum.photos/seed/g5s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Carving deity figures in each panel", "https://picsum.photos/seed/g5s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Final geometric border patterns", "https://picsum.photos/seed/g5s4/400/300")
            ),
            heritageStory = "Temple pillars in Hoysala architecture are never plain — every surface is covered with carvings telling stories from Hindu scriptures. A single pillar can have 50+ individual figures carved on it."
        ),
        Sculpture(
            id = "SK006",
            name = "Lakshmi Panel",
            imageUrl = "drawable://sculpture06",
            price = "₹55,000",
            style = "Hoysala",
            description = "Goddess Lakshmi flanked by elephants in traditional Gaja Lakshmi form.",
            imageId = R.drawable.sculpture06,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Flat granite slab for panel work", "https://picsum.photos/seed/g6s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Outlining Lakshmi and elephant positions", "https://picsum.photos/seed/g6s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Carving lotus flowers and water pots", "https://picsum.photos/seed/g6s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Polishing and border decoration", "https://picsum.photos/seed/g6s4/400/300")
            ),
            heritageStory = "Gaja Lakshmi — Lakshmi flanked by elephants — is one of the most auspicious images in Hindu tradition. This form represents prosperity, abundance and royal grace."
        ),
        Sculpture(
            id = "SK007",
            name = "Saraswati Playing Veena",
            imageUrl = "drawable://sculpture07",
            price = "₹70,000",
            style = "Hoysala",
            description = "Goddess of knowledge and arts playing the veena in graceful pose.",
            imageId = R.drawable.sculpture07,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "White granite selection for Saraswati", "https://picsum.photos/seed/g7s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Carving the seated graceful posture", "https://picsum.photos/seed/g7s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Detailed veena strings and swan", "https://picsum.photos/seed/g7s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Book, lotus and final polishing", "https://picsum.photos/seed/g7s4/400/300")
            ),
            heritageStory = "Saraswati is the goddess of knowledge, music and arts. She is depicted holding a veena, book, rosary and lotus. The finest Saraswati sculptures are considered a Shilpi's masterpiece."
        ),
        Sculpture(
            id = "SK008",
            name = "Durga Mahishasura",
            imageUrl = "drawable://sculpture08",
            price = "₹1,50,000",
            style = "Dravidian",
            description = "Goddess Durga slaying the buffalo demon in dynamic action pose.",
            imageId = R.drawable.sculpture08,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Large granite block for complex sculpture", "https://picsum.photos/seed/g8s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Carving the 10 armed goddess outline", "https://picsum.photos/seed/g8s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Each weapon and the demon below", "https://picsum.photos/seed/g8s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Lion mount and final details", "https://picsum.photos/seed/g8s4/400/300")
            ),
            heritageStory = "Durga Mahishasura Mardini is the most complex sculpture a Shilpi can attempt. The goddess is shown with 10 arms each holding a different weapon, mounted on a lion, slaying the buffalo demon Mahishasura."
        ),
        Sculpture(
            id = "SK009",
            name = "Krishna with Flute",
            imageUrl = "drawable://sculpture09",
            price = "₹85,000",
            style = "Hoysala",
            description = "Young Krishna in Tribhanga pose playing the flute with peacock feather crown.",
            imageId = R.drawable.sculpture09,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Smooth black granite for Krishna", "https://picsum.photos/seed/g9s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "The S-curve Tribhanga posture", "https://picsum.photos/seed/g9s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Flute fingers and peacock feather", "https://picsum.photos/seed/g9s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Cow and calf at the feet", "https://picsum.photos/seed/g9s4/400/300")
            ),
            heritageStory = "The flute playing Krishna in Tribhanga — the triple bend posture — is one of the most beloved images in Indian sculpture. Krishna sculptures from Shivarapatna are exported to temples in USA, UK, Australia and Southeast Asia."
        ),
        Sculpture(
            id = "SK010",
            name = "Shiva Lingam",
            imageUrl = "drawable://sculpture10",
            price = "₹40,000",
            style = "Dravidian",
            description = "Sacred Shiva Lingam with Nandi face carved on the front in traditional style.",
            imageId = R.drawable.sculpture10,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Cylindrical granite block selection", "https://picsum.photos/seed/g10s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Turning the cylindrical Lingam form", "https://picsum.photos/seed/g10s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Carving the Pitha and Nandi face", "https://picsum.photos/seed/g10s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Mirror polishing for sanctification", "https://picsum.photos/seed/g10s4/400/300")
            ),
            heritageStory = "The Shiva Lingam is the most sacred object in Shaivism. Despite its simple form, creating a perfect Lingam requires great skill — the proportions must follow strict Agama Shastra guidelines."
        ),
        Sculpture(
            id = "SK011",
            name = "Hanuman Idol",
            imageUrl = "drawable://sculpture11",
            price = "₹50,000",
            style = "Dravidian",
            description = "Powerful Hanuman idol in Veera pose carrying the Sanjeevani mountain.",
            imageId = R.drawable.sculpture11,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Selecting strong granite for Hanuman", "https://picsum.photos/seed/g11s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Carving the powerful standing pose", "https://picsum.photos/seed/g11s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Adding tail, mace and mountain", "https://picsum.photos/seed/g11s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Final polishing and sanctification", "https://picsum.photos/seed/g11s4/400/300")
            ),
            heritageStory = "Hanuman is the symbol of strength and devotion. Stone Hanuman idols are among the most commonly installed deities in South Indian temples."
        ),
        Sculpture(
            id = "SK012",
            name = "Parvati Standing",
            imageUrl = "drawable://sculpture12",
            price = "₹75,000",
            style = "Hoysala",
            description = "Goddess Parvati in elegant standing pose with lotus and deer.",
            imageId = R.drawable.sculpture12,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "White granite for Parvati", "https://picsum.photos/seed/g12s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Elegant standing figure outline", "https://picsum.photos/seed/g12s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Jewellery and facial features", "https://picsum.photos/seed/g12s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Lotus and deer detailing", "https://picsum.photos/seed/g12s4/400/300")
            ),
            heritageStory = "Parvati is the goddess of love and devotion, consort of Shiva. Her sculptures are known for their graceful feminine form and elaborate jewellery."
        ),
        Sculpture(
            id = "SK013",
            name = "Murugan with Vel",
            imageUrl = "drawable://sculpture13",
            price = "₹90,000",
            style = "Dravidian",
            description = "Lord Murugan holding the divine Vel spear with peacock mount.",
            imageId = R.drawable.sculpture13,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Black granite for Murugan", "https://picsum.photos/seed/g13s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Standing warrior pose outline", "https://picsum.photos/seed/g13s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Vel spear and peacock carving", "https://picsum.photos/seed/g13s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Crown and armour detailing", "https://picsum.photos/seed/g13s4/400/300")
            ),
            heritageStory = "Murugan is the god of war and victory, especially revered in Tamil Nadu and Karnataka. He is depicted holding the Vel — a divine spear given by his mother Parvati."
        ),
        Sculpture(
            id = "SK014",
            name = "Garuda Vahana",
            imageUrl = "drawable://sculpture14",
            price = "₹65,000",
            style = "Hoysala",
            description = "Garuda the divine eagle vehicle of Vishnu in majestic spread wing pose.",
            imageId = R.drawable.sculpture14,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Large granite for Garuda wings", "https://picsum.photos/seed/g14s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Eagle body and wing outline", "https://picsum.photos/seed/g14s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Wing feathers and human face", "https://picsum.photos/seed/g14s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Snake details and final polish", "https://picsum.photos/seed/g14s4/400/300")
            ),
            heritageStory = "Garuda is the divine eagle and vehicle of Lord Vishnu. Garuda sculptures are placed at temple entrances as protectors."
        ),
        Sculpture(
            id = "SK015",
            name = "Brahma Four Faces",
            imageUrl = "drawable://sculpture15",
            price = "₹1,10,000",
            style = "Hoysala",
            description = "Lord Brahma the creator with four faces and four arms holding sacred objects.",
            imageId = R.drawable.sculpture15,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Large granite block for Brahma", "https://picsum.photos/seed/g15s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Four faced figure outline", "https://picsum.photos/seed/g15s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Each face with different expression", "https://picsum.photos/seed/g15s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Vedas, lotus, kamandalu details", "https://picsum.photos/seed/g15s4/400/300")
            ),
            heritageStory = "Brahma is the creator of the universe with four faces looking in four directions representing the four Vedas. Brahma sculptures are rare and considered highly auspicious."
        ),
        Sculpture(
            id = "SK016",
            name = "Indra on Elephant",
            imageUrl = "drawable://sculpture16",
            price = "₹1,30,000",
            style = "Hoysala",
            description = "King of gods Indra seated on the divine white elephant Airavata.",
            imageId = R.drawable.sculpture16,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Massive granite for Indra and elephant", "https://picsum.photos/seed/g16s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Elephant and rider outline", "https://picsum.photos/seed/g16s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Elephant tusks and Indra crown", "https://picsum.photos/seed/g16s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Thunderbolt and royal details", "https://picsum.photos/seed/g16s4/400/300")
            ),
            heritageStory = "Indra is the king of gods and lord of rain and thunder. He rides the magnificent white elephant Airavata. This is one of the grandest sculptures a Shilpi can create."
        ),
        Sculpture(
            id = "SK017",
            name = "Apsara Dancer",
            imageUrl = "drawable://sculpture17",
            price = "₹55,000",
            style = "Hoysala",
            description = "Celestial dancer Apsara in graceful Bharatanatyam pose with ornate jewellery.",
            imageId = R.drawable.sculpture17,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Smooth granite for dancer figure", "https://picsum.photos/seed/g17s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Dynamic dance pose outline", "https://picsum.photos/seed/g17s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Jewellery and costume carving", "https://picsum.photos/seed/g17s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Facial expression and final polish", "https://picsum.photos/seed/g17s4/400/300")
            ),
            heritageStory = "Apsaras are the celestial dancers of heaven. Hoysala temples are famous for their Apsara sculptures showing dancers in various classical poses."
        ),
        Sculpture(
            id = "SK018",
            name = "Varaha Avatar",
            imageUrl = "drawable://sculpture18",
            price = "₹80,000",
            style = "Dravidian",
            description = "Vishnu in Varaha boar avatar lifting the earth goddess from the ocean.",
            imageId = R.drawable.sculpture18,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Large granite for Varaha", "https://picsum.photos/seed/g18s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Boar head human body outline", "https://picsum.photos/seed/g18s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Earth goddess on tusks", "https://picsum.photos/seed/g18s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Ocean waves and serpent details", "https://picsum.photos/seed/g18s4/400/300")
            ),
            heritageStory = "Varaha is the third avatar of Vishnu — a cosmic boar who dived into the primordial ocean to rescue the earth goddess Bhudevi from the demon Hiranyaksha."
        ),
        Sculpture(
            id = "SK019",
            name = "Narasimha Avatar",
            imageUrl = "drawable://sculpture19",
            price = "₹95,000",
            style = "Hoysala",
            description = "Fierce lion man Narasimha avatar of Vishnu in attacking pose.",
            imageId = R.drawable.sculpture19,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Strong granite for fierce Narasimha", "https://picsum.photos/seed/g19s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Lion head human body outline", "https://picsum.photos/seed/g19s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Mane claws and fierce expression", "https://picsum.photos/seed/g19s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "Demon and final battle scene", "https://picsum.photos/seed/g19s4/400/300")
            ),
            heritageStory = "Narasimha is the fourth avatar of Vishnu — half man half lion who emerged from a pillar to destroy the demon Hiranyakashipu."
        ),
        Sculpture(
            id = "SK020",
            name = "Trivikrama Vamana",
            imageUrl = "drawable://sculpture20",
            price = "₹1,00,000",
            style = "Hoysala",
            description = "Vamana avatar of Vishnu in cosmic stride covering earth sky and heaven.",
            imageId = R.drawable.sculpture20,
            timelineSteps = listOf(
                TimelineStep("STEP 1 · RAW STONE", "Tall granite slab for Trivikrama", "https://picsum.photos/seed/g20s1/400/300"),
                TimelineStep("STEP 2 · ROUGH SHAPE", "Giant striding figure outline", "https://picsum.photos/seed/g20s2/400/300"),
                TimelineStep("STEP 3 · FINE DETAILING", "Three worlds in three steps", "https://picsum.photos/seed/g20s3/400/300"),
                TimelineStep("STEP 4 · FINISHED WORK", "King Bali and umbrella details", "https://picsum.photos/seed/g20s4/400/300")
            ),
            heritageStory = "Trivikrama is Vishnu in his giant cosmic form. With three giant strides he measured earth sky and heaven."
        )
    )
}