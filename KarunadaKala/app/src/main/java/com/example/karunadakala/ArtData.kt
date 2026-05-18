package com.example.karunadakala


data class ArtForm(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    val location: String,
    val imageRes: Int,
    val artisanName: String
)

val karnatakaArts = listOf(
    ArtForm(1, "Yakshagana", "Yakshagana is a traditional theater form that combines dance, music, dialogue, costume, make-up, and stage techniques with a unique style. Traditionally presented from dusk to dawn, its stories are drawn from Ramayana and Mahabharata. The performers wear elaborate headgears (Kirita) and vibrant costumes. It serves as a medium for moral education and spiritual growth for the local community.", "Performance", "Udupi", R.drawable.yakshagana, "Guru Sanjeeva"),
    ArtForm(2, "Bidriware", "Bidriware is a metal handicraft from Bidar developed in the 14th century. It is made from a blackened alloy of zinc and copper, inlaid with thin sheets of pure silver. The soil of the Bidar fort is uniquely used to give the metal its deep black color. It has obtained a Geographical Indication (GI) registry and is highly prized globally.", "Handicraft", "Bidar", R.drawable.bidriware, "Maqbool Ahmed"),
    ArtForm(3, "Kinnala Toys", "Kinnala craft is a traditional wooden craft from Koppal. The toys are made from Polki wood and a special paste of tamarind seeds. A unique feature is the 'Lajwara' or gold embossing technique. Every toy is handcrafted, representing the rich folk tradition of North Karnataka and the legacy of the Vijayanagara Empire.", "Handicraft", "Koppal", R.drawable.kinnala, "Shanthappa C."),
    ArtForm(4, "Channapatna Toys", "Known as the 'Toy Town,' Channapatna produces eco-friendly lacware toys made with ivory wood and non-toxic vegetable dyes. The craft dates back to the reign of Tipu Sultan. The wood is polished with high-speed lathes and lacquered using natural resins, making them safe for children and globally famous.", "Handicraft", "Channapatna", R.drawable.channapatna, "Venkatesh S."),
    ArtForm(5, "dollukunitha", "A high-energy drum dance of Karnataka, performed primarily by the Kuruba community. It involves large drums (Dollu) decorated with colored cloths. The performance is dedicated to Lord Beeraleshwara. It requires great physical stamina and is a symbol of bravery and devotion in rural heartlands.", "Performance", "Shimoga", R.drawable.dollu, "Ramesh Gowda"),
    ArtForm(6, "Ilkal Sarees", "Ilkal sarees take their name from the town in Bagalkot. They are distinct because of the 'Tope Teni' technique joining the body to the pallu. The sarees feature intricate 'Kasuti' embroidery. This craft has been practiced for over 1,200 years and is deeply rooted in the culture of North Karnataka.", "Handloom", "Ilkal", R.drawable.ilkal, "Mallamma Devi"),
    ArtForm(7, "Hampistonecarving", "The stone carving tradition in Hampi is a legacy of the Vijayanagara Empire. Artisans work with soapstone and granite to create miniature replicas of Hampi’s ruins like the Stone Chariot. Every curve follows the 'Shilpa Shastra,' keeping 14th-century architectural styles alive.", "Handicraft", "Hampi", R.drawable.hampi, "Krishna Bhat"),
    ArtForm(8, "Mysore Silk", "The symbol of Karnataka's royal heritage, Mysore Silk is known for 100% pure silk and genuine gold Zari. Produced by the KSIC, these sarees are lightweight and incredibly soft. It is a GI-tagged product and a mark of elegance and tradition in South Indian culture.", "Handloom", "Mysuru", R.drawable.mysore_silk, "Siddaraju M.")
)