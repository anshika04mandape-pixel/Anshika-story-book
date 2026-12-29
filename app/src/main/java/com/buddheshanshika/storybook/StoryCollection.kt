package com.buddheshanshika.storybook

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

const val AUTHOR_NAME = "Anshika Mandape"

data class Story(
    val id: Int,
    val title: String,
    val author: String,
    val category: String,
    val readTime: String,
    val rating: Float,
    val summary: String,
    val content: String,
    val emoji: String,
    val primaryColor: Color,
    val secondaryColor: Color
)

private val starryNightKingdomContent = """
Chapter 1: The Loose Silver Thread

In the celestial kingdom of Luminara, constellations were not merely lights scattered across the dark. They were living tapestries stitched every evening by the royal astronomers atop seven tall glass towers. From the castle gardens below, citizens pointed out Orion's glowing belt or the graceful curve of the Great Bear, never guessing that real silver threads held each star in place.

Princess Anshika loved climbing the highest observatory balcony after midnight, when the palace finally grew quiet and the breeze smelled of pine and cold stone. Master Astronomer Darin always scolded her whenever he caught her there.

"Princess, a proper royal should be dreaming beneath silk quilts," Darin sighed one crisp autumn night, adjusting his brass spectacles. "Not squinting at the sky in wool slippers."

"I'm not squinting," Anshika laughed, leaning carefully against the marble rail. "I'm listening. Doesn't the Great Bear sound a little quieter tonight?"

Before Darin could answer, a thin glint of moonlight drifted straight across Anshika's palm. A loose silver thread hung down from the sky, pulsing faintly like a shy firefly. When she gently tugged it, the thread did not snap. Instead, a shimmering staircase of stardust unrolled into the air right beside the tower, step by gleaming step.

"Stay here!" Darin gasped, grabbing for her sleeve—but Anshika was already grinning and lifting her lantern.

"Don't worry, Master Darin. I'll bring back your missing star before breakfast!"

Chapter 2: The Market Above the Clouds

The stardust staircase felt cool and surprisingly solid beneath her boots. As she climbed above the silver mist, clouds parted like velvet curtains to reveal a bustling lantern-lit workshop stretched across the sky. Tiny comets darted beneath glass arches, carrying spools of pale gold thread. Moon-weavers hummed old folk tunes while polishing crescent beads.

Near a crooked loom sat a small boy with ink smudges across his cheek and a lantern fox curled around his ankles. The boy looked terrified as another star flickered out beside him.

"Wait—please don't tell the Chief Weaver!" the boy blurted out the instant he spotted Anshika. "I'm Toby. I've been trying to knot this thread back together for an hour, and it keeps slipping away!"

The fox gave a soft, questioning yip and nudged Anshika's boot.

"I'm Anshika," she said, kneeling beside him. "I'm not here to tattle. Why are the threads loosening?"

Toby glanced over his shoulder and lowered his voice. "Everyone thinks I'm just clumsy. That's what I let them believe, anyway. The truth is worse: the silver thread isn't breaking because of my knots."

He lifted a glowing ribbon from the loom. It felt dry and fragile as autumn grass.

"Every star in Luminara stays bright only when someone below sends up a real wish," Toby whispered. "For months, almost nothing has reached us. Only hurried requests for gold, crowns, and winning arguments. The sky doesn't know how to weave those."

Chapter 3: The Secret of the Fading Sky

Anshika sat quietly on a wooden stool, thinking of her own kingdom. Lately, the palace council argued endlessly over taller walls and richer festivals. Even in the town square, people hurried past each other staring at bills and ledgers, rarely pausing to look up or ask how their neighbors were doing.

"So the Great Bear isn't falling apart," Anshika realized softly. "It's forgetting why people needed it in the first place."

Just then, a deep bell tolled across the rafters. The largest star in the constellation—the steady North Star—flickered sharply, nearly slipping off its pin. Wind howled through the cloud arches, snapping two more strands.

"Hold the fox's lantern higher!" Toby cried, grabbing the trembling ribbon before it vanished into the dark. "If the North Star goes dark, travelers in the sea below won't find their way home tonight!"

Anshika gripped the frayed silver end beside him. The cold wind stung her eyes, and for one breathless second she wondered if she was strong enough to mend something so vast. Then she remembered the fishermen singing outside the harbor, the mother lighting a porch lamp for her son, and Darin staying up late just to make sure she was safe.

"Think of something true, not loud," Anshika whispered to Toby.

Closing her eyes, she spoke aloud—a quiet wish not for glory or crowns, but simply that everyone looking up at the dark sky tonight would feel less alone.

Chapter 4: A Stitch of Light

A sudden warmth rushed through her fingers. The fragile ribbon turned bright molten silver, knitting cleanly back around the golden pin. Across the workshop, moon-weavers cheered softly as the North Star blazed steadier than anyone had seen in years.

Toby wiped his sleeve across his eyes and smiled. "That wasn't a royal wish at all."

"Good," Anshika teased gently. "Those are the hardest to weave anyway."

Before dawn, Toby and the little lantern fox guided her back to the edge of the cloud staircase. Toby pinned a tiny silver star-brooch onto her cloak.

"Keep it," he said. "Whenever the kingdom forgets to look up, it will glow."

When Anshika stepped back onto the glass balcony, Master Darin sat asleep beside two cold cups of tea—and jumped upright as the brooch chimed softly. She smiled and told him everything, from the moon-weavers to the boy who carried the sky's quietest secret.

The next evening, Princess Anshika declared a new tradition in Luminara: the Night of Honest Wishes. No parades, no fireworks—only rooftops filled with families, warm spiced milk, and neighbors sharing one quiet sky together. And every autumn since, high above the valley, the Great Bear shines a little brighter than the rest.
""".trimIndent()

private val clockworkPrincessContent = """
Chapter 1: Brass Spires and Attic Sparks

Clockwork City gleamed beneath the morning sun like a giant pocket watch. Steam-powered airships glided between copper towers, glass tramcars hummed along elevated tracks, and at the heart of the central square stood the Grand Tower clock, keeping perfect time for three hundred years.

Almost everything in the city ran on strict schedules—except Princess Anshika's attic workshop. While courtiers practiced polite bows downstairs, Anshika sat hunched over a desk cluttered with sapphire mainsprings, tweezers, and sketches of flying machines.

"You're late for the royal fitting again," said her cousin Julian, leaning casually against the doorway with a smug grin. "Still gluing tin birds together?"

"It's not tin, it's hammered brass," Anshika muttered without looking up. "And Pippin will outfly any clockwork carriage at tomorrow's Grand Exhibition."

Julian chuckled, though his eyes flickered nervously toward the crystal-winged hummingbird resting on her velvet cushion. Everyone knew his father, the Minister of Industry, wanted Julian's silver-plated automaton horse to win the Exhibition prize—and control the city's engineering guild.

"Careful, cousin," Julian murmured as he turned down the stairs. "In this city, things that flutter too freely usually break."

Chapter 2: The Heartbeat of Pippin

Late that night, only one candle burned in the attic. Anshika carefully fitted the final gear—a tiny crystal heart wound with copper hairspring—into Pippin's chest.

"Please," she whispered, turning the brass key exactly three times.

For two anxious seconds, nothing happened. Then Pippin's stained-glass wings twitched, spread with a delicate shimmer of blue and gold, and beat so smoothly they barely stirred the candle flame. The little hummingbird hovered beside Anshika's nose and released a soft, bell-like trill that sounded uncannily like morning laughter.

She laughed in delight, tears stinging her eyes. "You did it, Pippin!"

Then she noticed something strange. Instead of circling her desk, Pippin darted straight toward the attic window and tapped anxiously against the glass, gazing down at the dark, forgotten Old Fountain hidden behind the Grand Tower. For years, the fountain's bronze clock-pendulum had been frozen solid, dry as dust.

"What's down there?" Anshika wondered aloud.

Chapter 3: The Sabotage at the Exhibition

The next evening, banners snapped overhead as thousands gathered in the Grand Hall. Julian's silver horse trotted smoothly across the stage to polite applause. Then it was Anshika's turn.

When she placed Pippin on the velvet pedestal and turned the key, the crowd gasped at the crystal wings catching the chandelier lights. Pippin rose gracefully into the air—until a sharp metallic snap echoed from beneath the stage!

Pippin's wings locked mid-beat. The little bird spiraled downward, and Anshika dove forward to catch it just inches from the marble floor.

"Looks like the princess's toy isn't exhibition-ready after all," the Minister announced smoothly.

Suddenly, Julian stepped forward, pale and shaken. He stared at the tiny wrench still hidden inside his coat pocket—then pulled it out and dropped it noisily on the stage.

"Stop!" Julian's voice trembled as the entire hall went silent. "Pippin didn't fail. I loosened the tension plate behind the curtain before the show. My father kept telling me winning was the only thing that mattered... and I panicked when I saw it actually sing."

Anshika stared at her cousin in stunned silence. Anger flared inside her chest—but when she saw the genuine shame in Julian's eyes, she knelt beside Pippin instead.

"Can you hand me your tiny screwdriver?" she asked quietly.

Julian blinked, hurried down the steps, and worked awkwardly beside her under the spotlight. Together, they straightened the bent gear—and just as the mainspring clicked home, Pippin shot straight past the stunned judges, out through the tall open skylight, and straight toward the dark Old Fountain.

Chapter 4: The City's Eternal Spring

Anshika and Julian raced down the cobblestone lane, the curious crowd trailing closely behind them. Pippin hovered above the rusted bronze pendulum of the silent fountain, tapped it gently with its beak, and let out three clear, ringing notes.

Deep beneath the stones, forgotten gears groaned awake. A hidden glass reservoir lit up with bright golden crystal-light, and clear water erupted upward in shimmering arcs. Within moments, delicate green ivy unfurled along the cold arches, bursting into pale spring blossoms that scented the entire square.

Master Horologist Verrin stared in awe. "The founders built the fountain to wake only when the city's heartbeat sang—not forced by ticking schedules, but by trust and wonder."

The Minister quietly stepped back, unable to meet anyone's eyes. Anshika looked at Julian, who swallowed hard and offered a small, embarrassed smile.

"I'm really sorry, Anshika. I don't deserve to help repair anything."

"Good thing I'm stubborn enough to give you a second chance," Anshika grinned, placing a spare brass gear into his palm. "We're opening a public workshop tomorrow—and you owe me at least fifty spotless gears."

Julian laughed for the first time all year. Overhead, Pippin circled once around the blooming fountain, its crystal wings shining like stained-glass lanterns under the stars.
""".trimIndent()

private val secretGardenContent = """
Chapter 1: The Key Beneath the Willow

Behind the manicured rose hedges of the royal orchard stood a tall stone wall buried beneath decades of thick ivy. Nestled inside that ivy was a rusted iron gate no locksmith in the valley had ever opened. Old gardener Mr. Rao warned every child who wandered near it to leave the lock alone.

"Some doors stay shut because they've earned their rest," he said gently, trimming a stray branch with careful hands.

Anshika, however, had never been good at ignoring quiet mysteries. One breezy Saturday afternoon, after heavy rain softened the soil beneath the oldest weeping willow, her boot brushed against something smooth and metallic tangled in the roots.

She dusted off the dirt and gasped. It was a solid golden acorn—no larger than her thumb, warm to the touch, and etched with tiny leaf patterns along its cap.

"Mr. Rao!" she whispered, staring back toward the ivy wall.

When she pressed the tip of the golden acorn into the rusted iron keyhole, the gate gave a deep, melodic chime like a wind harp. Slowly, heavy hinges creaked inward, scattering pale petals across her shoes.

Chapter 2: Songs of the Living Leaves

Beyond the wall stretched a hidden sanctuary untouched by time. Glowing lavender blossoms swayed even though there was no wind, humming a lullaby so gentle that Anshika's shoulders dropped with relief. Stream water flowed clear over pebbles shaped like crescent moons, and towering silver oaks rustled as if sharing quiet jokes.

"Well, well," whispered a deep, papery voice directly above her head. "It took someone fifty years to notice that acorn."

Anshika looked up sharply. A knot in the bark of the nearest oak had curved gently into the shape of a tired, smiling face.

"I'm Bramble," the tree murmured. "You're quieter than the last visitor."

"Who was the last visitor?" Anshika asked, stepping closer.

"A grieving queen who loved this garden so dearly she locked the gate to protect it," Bramble sighed, leaves drooping softly. "She meant to come back after the long winter. She never knew that sealing beauty away stops it from breathing."

Anshika noticed then that the far corner of the garden had turned pale gray. Several rosebuds hung tightly closed, struggling for air.

Chapter 3: The Whispering Frost

"Why are they wilting?" Anshika asked worriedly.

"Because the songs here were meant to be answered," Mr. Rao said softly from the open gate. He stood holding a worn watering can, eyes glistening with surprise. "My grandmother worked here when I was a boy. I thought the garden had died behind that wall."

"It didn't die," Bramble replied, shivering as a chill drifted across the pond. "It just grew lonely. Every secret needs a listener—or the silence turns to frost."

Anshika glanced back down the orchard path toward the town beyond the hill. Only weeks ago, a fierce flood had washed away the village market stalls, leaving neighbors exhausted, quiet, and discouraged.

"Mr. Rao," she said, her eyes shining. "What if we don't keep the gate secret anymore?"

"The iron will never shut properly again if you share the key," Bramble warned gently. "Once this place belongs to everyone, you won't be able to hide here alone."

Anshika looked at the fading gray corner—and then smiled firmly. "I'd rather share a living garden than lock up a dying one."

Chapter 4: A Garden for Everyone

The very next morning, Anshika and Mr. Rao hung lanterns along the ivy path and invited every family in the valley—especially the children who had lost their school courtyard to the flood.

At first, the townspeople entered in hushed amazement. Then a little boy hummed back to the lavender flowers. A grandmother laughed as a low oak branch gently dipped a peach toward her shawl. Neighbors who hadn't smiled in weeks sat beside the moon-stone stream sharing bread, tea, and quiet stories.

By sunset, the gray corner had burst into bright golden marigolds and climbing jasmine, filling the air with warm music that drifted clear down into the valley homes.

Every evening after that, Anshika still visited Bramble—not to hide from the world, but to listen to the laughter echoing safely through the open iron gate.
""".trimIndent()

private val dragonTeaContent = """
Chapter 1: Steam Instead of Smoke

High in the emerald peaks of the Misty Mountains, dragons were supposed to be terrifying. They roared across canyons, piled up heaps of stolen silver, and frightened sheep farmers into locking their shutters before dusk.

Pyro, however, had never cared much for gold or shouting.

With shimmering emerald scales and spectacles perched gently across his snout, Pyro preferred boiling spring water using a polite puff of warm steam from his left nostril. Inside his cozy cave hung neatly labeled jars of chamomile, mint, roasted ginger, and wildflower honey—and a wooden sign painted carefully by paw: *Knock Softly. Scones Ready at Four.*

His biggest worry was not knights or storms. It was Ignis, the huge crimson elder dragon from the upper ridge.

"You're an embarrassment to claws everywhere," Ignis grumbled one misty morning, peeking disdainfully at Pyro's lace tablecloth. "Tea? Scones? What happens if villagers climb up here?"

"I'd probably set out extra cups," Pyro said cheerfully, sliding a tray of warm strawberry scones out of his stone oven.

Ignis snorted a puff of black smoke—though he did accidentally swallow a falling crumb and quickly pretended he hadn't liked it.

Chapter 2: An Unexpected Guest

That very afternoon, thunder rolled across the ridge, soaking the winding mountain path in cold rain. Just as Pyro was lighting his kettle lantern, a frantic knock rattled the curved wooden door.

Pyro swung it open to find a shivering girl wrapped in a muddy yellow cloak, clutching a bent brass compass.

"Oh, goodness!" Pyro exclaimed, immediately stepping aside. "Come in, come in! You're soaked to the ears!"

Princess Anshika blinked up at the politely bowing green dragon—and burst out laughing out of pure relief. "I thought I was lost forever! Wait... do you smell like cinnamon?"

"Strawberry scones, actually, though I added a pinch of nutmeg," Pyro beamed. "I'm Pyro. Would you like spiced chamomile?"

Within ten minutes, Anshika was curled beside the crackling hearth with a warm mug in both hands, listening intently as Pyro admitted how lonely it felt living between suspicious villages and proud dragons who laughed at his baking.

"Everyone assumes roaring is the only way to be brave," Pyro sighed softly.

"They clearly haven't tried telling the truth over tea," Anshika smiled.

Chapter 3: Torches on the Ridge

The warmth didn't last long. Near twilight, distant shouting echoed up the gorge. Pyro peeked outside the cave arch—and his scales turned pale gray.

A line of glowing torches crept steadily up the mountain trail. Worried villagers from Cloverbrook, carrying pitchforks and iron pans, had heard rumors of a missing princess spotted heading into dragon territory.

"They're coming for you!" Anshika gasped.

"No—they're coming to protect you," Pyro corrected calmly, though his knees shook slightly. "If Ignis sees torches, he'll breathe fire to scare them away, and someone will get hurt."

Sure enough, heavy shadows swept across the fog above them. Ignis landed loudly on the ledge outside, wings flaring wide and throat glowing bright orange.

"Stand back, little baker!" Ignis roared. "I'll clear these humans off our mountain!"

"Stop!" Pyro yelled—loudly enough to startle himself. He stepped boldly between the towering crimson dragon and the terrified villagers halting on the muddy slope below.

"Nobody is burning anyone tonight!" Pyro declared, lifting a steaming copper kettle and a tall basket of scones. "Anshika is completely safe! And everyone is freezing out here in the rain!"

Chapter 4: The Misty Mountain Tea Party

For five agonizing seconds, the only sound was pattering rain. Then Anshika stepped right beside Pyro, waving her yellow lantern high.

"It's true!" she called down. "Pyro rescued me from the storm—and makes the best tea in the kingdom!"

Slowly, the village baker squinted up through the drizzle, lowered his iron pan, and sniffed the air cautiously. "Wait... is that fresh nutmeg?"

Before Ignis could muster another grumble, Pyro had laid out warm quilts across the dry cave floor and poured steaming cups for thirty drenched villagers. Laughter soon replaced frightened whispers. Children giggled watching Pyro blow tiny heart-shaped steam rings, and the Cloverbrook baker eagerly traded recipes for raspberry jam.

At the back of the cave, Ignis sat pretending to polish his claws—until Anshika quietly slid a plate of honey ginger scones beside his tail.

Ignis glanced left, glanced right, popped two into his mouth in one crunch, and cleared his throat gruffly.

"Acceptable," he rumbled. "Slightly too little ginger next time."

Pyro grinned so wide his spectacles slipped down his snout. From that autumn onward, Cloverbrook and the Misty Mountains held an annual Tea & Storm Festival every rainy season—proving that sometimes the bravest thing a dragon can offer is a warm chair and an extra cup.
""".trimIndent()

private val journeyThroughStarlightContent = """
Chapter 1: The Ship at the Window

When twilight draped the valley in amethyst and warm amber, the little wooden clock on Anshika's bedside table chimed eight soft notes. Outside her window, ordinary clouds lingered lazily near the rooftops—except for one.

That cloud drifted closer, silver-rimmed and glowing softly like milk under moonlight. As it settled gently beside the glass, sails spun from pale moonbeams unfurled above a smooth hull carved from fluffy summer fog.

A gentle tap sounded against the pane. Perching on the brass rail stood a plump white owl wearing a tiny navy captain's cap.

"All aboard the Dream Ship, Anshika," Captain Lunette whispered in a voice warm as a blanket. "Tonight the Milky Way has a small passenger who needs your help falling asleep."

Chapter 2: The Shy Little Comet

Anshika climbed lightly onto the cloud deck, amazed at how safe and springy it felt beneath her pajamas. The ship glided smoothly over silver hills, quiet lakes, and sleeping rooftops until the sky opened into a vast indigo sea dotted with humming constellations.

Curled nervously near the front lantern sat a tiny golden comet named Flicker, covering his sparkling tail with both hands.

"Hello," Anshika whispered, sitting softly beside him. "Why aren't you racing across the sky with the other comets?"

"Because they told me comets burn out once they cross the horizon," Flicker sniffled, a tiny tear turning into a shimmering droplet of dew. "What if I disappear and everyone forgets I ever glowed?"

Captain Lunette gently tucked a wool star-blanket around Flicker's shoulders and turned the ship toward the quietest cove of the night sky—the Harbor of Lullabies.

Floating above the calm mist were thousands of soft glowing bubbles, each cradling a peaceful dream from below. A baby laughed in its sleep inside one; a tired sailor dreamed of safe harbor lights inside another.

"Look closely, Flicker," Anshika said softly.

The little comet peeked over the rail—and gasped. Inside every gentle dream shimmered pale golden streaks just like his own tail.

"Comets don't vanish," Captain Lunette explained warmly. "When their journey finishes, their spark softens into sweet songs that keep dreamers safe until morning."

Chapter 3: Home Before Sunrise

Flicker's glow steadied immediately—no longer nervous and crackling, but soft and serene like a bedside night-light.

"Can I glide slowly this time?" Flicker asked shyly. "Just once, across the sleepy meadow?"

"The whole sky is cheering for you," Anshika smiled.

Together on the bow, Anshika hummed a quiet lullaby while Flicker stepped gracefully onto the river of starlight. He swept in a wide, peaceful arc over the sleeping valley, scattering pale silver silence down onto tired streets and quiet bedrooms.

When the Dream Ship drifted gently back beside Anshika's window, the stars had begun to pale toward soft morning peach. Anshika slipped back under her quilt, already half-asleep, listening to Captain Lunette's soft hoot fading into the clouds.

When sunlight brushed her eyelids hours later, Anshika woke feeling lighter than air—smiling at a single tiny speck of shimmering silver dust resting peacefully on her windowsill.
""".trimIndent()

private val anshikaTheFriendshipContent = """
Chapter 1: Two Umbrellas and a Shared Bench

It poured the kind of monsoon rain that turned the college courtyard into a mirror of puddles and rushing laughter. On her very first morning, Anshika stood trapped beneath the narrow tin awning outside Block B, juggling a soggy notebook, a slipping backpack strap, and a bright blue umbrella whose metal rib had just snapped sideways.

"Well," a cheerful voice beside her remarked, "I've seen umbrellas surrender before, but never in the first five minutes."

Anshika turned to find a girl with messy braided hair, sharp bright eyes, and a warm grin that instantly cut through the gray afternoon. She held a sturdy yellow umbrella tipped generously toward Anshika's drenched shoulder.

"I'm Riya," she said, nudging Anshika's elbow toward the dry circle. "Come on—canteen samosas sell out before the second bell."

"Anshika," she laughed, hopping carefully over a muddy stream. "And for the record, this umbrella was completely brave yesterday."

"Sure it was," Riya teased, already leading the way.

At the crowded canteen, only one corner bench remained free, shared with Kabir—a loud, endlessly curious classmate who immediately announced that yellow-and-blue umbrellas meant they were officially launching a rain-protection startup. Within ten minutes, three strangers were arguing seriously about the crispest chutney ratio, laughing until tears spilled down their cheeks.

Neither Anshika nor Riya knew it yet, walking back down the wet hallway side by side, that a snapped umbrella rib had just given them a friend for life.

Chapter 2: Midnight Calls and Endless Laughter

Seasons moved quickly after that rainy morning, and somehow every ordinary day became softer because Riya was part of it.

They developed a language of tiny habits nobody else needed to understand. Riya left neatly folded sticky notes inside Anshika's textbooks whenever exams got overwhelming—never long speeches, just simple reminders like *Drink water, stop panicking, I saved you half my biscuits.* Anshika, the quieter planner of the two, always listened when Riya doubted herself late at night, reminding her gently how effortlessly she brightened every room she entered.

During final-year project week, their video calls stretched past midnight. One exhausted Tuesday, Kabir joined the call holding a broom as a microphone and convinced them to rehearse their presentation like a dramatic soap opera. They laughed so hard Anshika's mother knocked on the door thinking she was crying.

After their last exam, the three of them sat on Riya's breezy terrace sharing steaming cutting chai while orange twilight melted into city lights.

"Promise me something," Riya said softly, kicking her sneakers gently against the parapet wall. "Even if we end up in different cities someday, we don't become two people who only send 'Happy Birthday' texts once a year."

"Deal," Anshika promised immediately, bumping Riya's shoulder with hers. "No matter how busy we get, there's always a seat saved."

"I'm holding you both to free chai forever," Kabir chimed in solemnly, snapping a slightly blurry selfie of the three of them grinning into the wind.

Chapter 3: The Silent Week

Real friendships rarely break from one big storm. More often, they bend under tired words and assumptions left unchecked.

Two months before the annual cultural fest, Anshika poured weeks of late nights into writing the script for her team's stage play—sharing the draft only with Riya and trusting her with one personal detail inspired by a difficult year her family had gone through.

Then, on a hectic Wednesday afternoon, a screenshot exploded inside the fest planning group chat. Someone had leaked a rough paragraph of Anshika's script—the exact personal scene she thought only Riya knew—paired with mocking comments from another team member.

Anshika's heart dropped straight into her stomach. Before she could breathe clearly, a senior casually remarked, "Didn't Riya stay late talking to the fest coordinator yesterday?"

Hurt moved faster than reason. When Riya waved warmly across the corridor an hour later, Anshika looked straight past her and walked into the auditorium.

Riya blinked, hurried after her, and caught her arm gently. "Hey—are you okay? Why aren't you looking at me?"

"I think you already know," Anshika said quietly, her voice trembling with disappointment. "I trusted you with something personal. That wasn't supposed to end up on everyone's phones."

Riya froze, color draining from her face. "Anshika, wait—I would *never*—"

"Please," Anshika whispered, pulling away before tears could fall. "I just need some space right now."

For seven long days, the world felt painfully loud yet hollow. Their favorite corner bench sat empty. Anshika stared at Riya's chat window three times every night, typing half an apology or an angry question, then deleting every letter before hitting send. Pride hurt—and silence hurt even worse.

Chapter 4: What Was Left Unsaid

On the eighth afternoon, rain clouds gathered again outside the library steps. Anshika stood alone organizing her notes when Kabir dropped heavily onto the bench beside her—without a single joke on his face.

"I'm tired of watching both of you pretend you're fine," Kabir said honestly. "You're miserable, and Riya hasn't laughed once all week."

Anshika looked away, jaw tight. "She broke my trust, Kabir."

Without arguing, Kabir pulled a slightly crumpled cream envelope from his backpack and laid it squarely on her open binder.

"Then explain why Riya left this for you inside the library return desk on Wednesday morning—*before* anyone even told you about the leak—and refused to defend herself loudly because she didn't want to start a scene."

Anshika frowned, heart thumping sharply as she tore open the seal.

Inside lay her missing flash drive—the one she had accidentally dropped inside the crowded computer lab—wrapped inside a neat folded sheet in Riya's familiar slanted handwriting:

*Anshika—I found your drive plugged into Lab System 4! Dev had already copied a draft paragraph to tease the fest committee before I caught him. I made him delete it off the public drive and took the blame for delaying the script submission so the coordinators wouldn't disqualify your team or question your family. I couldn't stop the screenshot he'd already taken before I walked in—and I'm so sorry I didn't reach there five minutes sooner. Tell me whatever you need when you're ready. No rush.*

A heavy lump rose straight up into Anshika's throat. The world blurred instantly behind hot tears.

"Why didn't she tell me in the corridor?" Anshika whispered brokenly.

"Because you were already hurting," Kabir answered softly, resting a hand briefly on her shoulder. "And Riya loves you enough to look wrong for a week rather than push you while you were upset."

Chapter 5: Rain Outside the Old Café

Anshika didn't wait for the rain to ease. She grabbed her bag and practically ran across the soaked street toward the little corner café where they always celebrated small victories.

Through the fogged window, Riya sat quietly near the edge table, tracing slow circles around two untouched cups of hot masala chai.

When the wooden door chimed open, Riya looked up—and froze.

Anshika stood dripping near the mat, holding the crumpled cream letter tightly against her chest. Neither of them cared who watched.

"I'm so sorry," Anshika choked out, stepping quickly beside her table. "I stopped listening the second I got scared. I should have asked you—I should have *known* you better than a screenshot."

Riya let out a shaky breath, her eyes filling instantly as she stood up. "And I'm sorry I stayed quiet too long waiting for you to read that note. I missed you so much this week it was ridiculous."

They wrapped their arms tightly around each other right between two startled café chairs, laughing through messy tears until the barista quietly slid fresh tissues across the counter.

"Please tell me you didn't drink both cups," Anshika sniffled, glancing down at the cooling mugs.

"Wait—of course not," Riya laughed, wiping her cheek with her sleeve. "I ordered yours ten minutes ago just in case you finally stopped being stubborn."

Outside, monsoon rain tapped gently against the windowpane—sounding strangely like home.

Chapter 6: Always a Seat Saved

Three years later, life carried them in bright, demanding directions. Anshika stepped into a new career in a busy city while Riya moved across the coast for her dream design studio. Weeks sometimes rushed past in deadlines and traffic, and yet the promise on that terrace never faded.

Late on Anshika's birthday evening, a small brown cardboard parcel arrived at her apartment door—no glossy ribbon, just messy tape and familiar slanted handwriting across the label.

Inside lay two hand-wrapped tea bags, a tiny brass keychain shaped like a yellow umbrella, and a framed copy of the blurry rooftop selfie Kabir had taken years ago. Tucked neatly beneath the photo was a small folded sticky note:

*Drink water. Stop overthinking. And check your doorbell at seven—I booked a train ticket because someone still owes me half a biscuit and a proper birthday hug.*

Before Anshika could even laugh out loud through sudden happy tears, a cheerful knock rattled her front door.

She swung it open—and there stood Riya with a wet yellow umbrella tilted over her shoulder, grinning the exact same grin from that rainy bench years ago.

True friendship never promised flawless days or zero storms. It promised something much stronger: honesty when words got tangled, laughter when life felt heavy, and two hearts that always saved each other a seat.
""".trimIndent()

private val glassForestContent = """
Chapter 1: The Trees That Remember

Beyond the foggy stone river stood Eldermere—a quiet forest where every oak trunk gleamed clear as river ice and every falling leaf chimed softly like sea glass. Villagers warned children never to lie beneath its boughs, for the forest remembered every careless promise spoken inside it.

When a sudden unnatural frost settled over Hollowbrook in the middle of spring, dimming even the brightest oil lanterns, the village elders turned to young courier Mira.

"Take this brass cage to the heart of Eldermere," the Elder murmured, pressing cold metal into her hands. "The crystal willow holds one ember of true sunlight. Bring it back before dusk."

Her cautious older brother Bram hurried beside her to the stepping stones. "Be careful, Mira. Don't promise anything you can't keep."

"I'm only fetching a spark, Bram," Mira smiled nervously. "How hard can it be?"

Chapter 2: Chimes in the Fog

Inside the forest, frost sparkled brightly across glass ferns. Whenever Mira spoke kindly about home—remembering her mother's warm soup or Bram patching her worn cloak—the branches overhead chimed with delicate harp notes.

Yet the instant Bram muttered darkly, "We'll be rich heroes if we save the valley," a sharp, dissonant crack echoed down an icy oak trunk, silencing every bird.

"Stop!" Mira whispered, catching his sleeve. "The forest heard that."

Deeper into the glade, wind carried faint sobbing—not from an animal, but from beneath the wide crystal roots of a towering weeping willow. Nestled inside a hollow of translucent bark pulsed a small golden ember, dimmer than a candle flame.

Before Mira could lift the brass cage closer, faint silver letters lit up across the willow's trunk:

*One spark was freely given before. It returned cold because a promise was broken.*

Chapter 3: The Unfinished Promise

Mira knelt slowly in the snow. Suddenly, the ice beside the ember shifted, revealing a faded wooden badge stamped with the crest of Hollowbrook—her own grandfather's courier emblem.

Her breath caught. "Bram... look."

She remembered old whispers from the village: years ago, after a terrible drought, her grandfather had carried a spark out of Eldermere promising to plant three new orchards for the forest's border once rain returned. He fell ill, then grew afraid people would laugh if he spoke of crystal trees—so the promise sat forgotten.

"The cage won't hold it," Mira realized quietly, setting the brass bars carefully down onto the moss. "The forest isn't punishing us. It's grieving."

Bram hesitated, staring at his shaking hands. "So what do we do? If we go back empty-handed, the frost stays."

Mira laid both bare palms gently near the glowing roots. Her voice shook slightly, yet rang utterly steady across the quiet trees.

"I'm sorry our village forgot," she whispered. "I can't undo old silence. I promise we will plant those orchards starting tomorrow morning—not because we want a reward, but because we owe the forest honesty."

Chapter 4: Symphony of Dawn

For a long heartbeat, only frost sighed through the ferns. Then the golden ember leaped warmly between Mira's fingers—never burning, only humming gently like sunlight on fresh water.

From high overhead, every single glass branch erupted into a soaring cascade of silver music so bright and clear that winter fog peeled backward across three valleys. Inside the clearing, tiny green sprouts pushed bravely through melted moss.

Back in Hollowbrook, lanterns flared warmly gold as startled townspeople cheered. The very next sunrise, long before anyone asked them to, Mira and Bram walked back toward the river edge carrying sacks of apple saplings, cedar seeds, and warm bread—keeping a promise that made Eldermere sing every spring thereafter.
""".trimIndent()

private val phoenixFeatherContent = """
Chapter 1: Sparks in the Flour Barrel

Above the crooked stone chimneys of Emberfall soared the legendary phoenix, spotted scarcely once in a hundred years. Townspeople painted its crimson wings on harbor signs for luck, never expecting anything more magical than fresh sea salt and morning bread.

So nobody was more startled than shy baker's apprentice Kiran when a single glowing crimson feather drifted straight down the chimney flue and nestled gently inside his open barrel of wheat flour.

Kiran jumped back, gripping his wooden rolling pin like a shield. "Master Mela! Did the chimney catch fire?"

Master Mela squinted over her spectacles at the soft crackling glow. "Doesn't burn flour," she whistled softly, amazed. "Wait—keep it wrapped safely in linen under your apron until we figure out what to do."

Kiran—who worried constantly over every slightly crooked loaf—tucked the feather carefully over his heart. That afternoon, something astonishing happened: every sourdough loaf rose taller, crisper, and smelled faintly of cinnamon and warm summer rain. Customers lined clean down the cobblestone street.

Chapter 2: The Fading Ovens

For a whole joyful week, Kiran felt braver than he had in years. He stopped stammering when speaking to Harbor Captain Dev, joked gently with delivery children, and even baked honey buns for stray harbor gulls.

Then, on the night a violent autumn gale struck Emberfall, the bakery's glowing warmth abruptly vanished. Kiran pulled out the linen bundle—and gasped. The radiant crimson feather had dimmed to tired copper ash.

"I broke it!" Kiran panicked, tears welling up. "I kept it all to myself and ruined our luck!"

Master Mela rested a flour-dusted hand steadily on his shoulder. "Listen, boy. When the wind slams hardest against the harbor, maybe fire isn't meant to sit inside one cozy kitchen."

Right on cue, a sharp warning horn echoed down the cliffside! Captain Dev burst through the door, rain streaming down his beard.

"The gale shattered the lighthouse oil lamp!" he shouted. "Seven fishing boats are blinded behind the jagged rocks—they'll crash within twenty minutes!"

Chapter 3: The Winding Stairs

Kiran didn't pause to think about crooked loaves or shaky knees. Wrapping the dimming feather safely inside a clear glass storm lantern, he raced beside Captain Dev up the slick limestone steps toward the howling lighthouse tower.

Rain whipped fiercely across the curved spiral staircase. Halfway up, a gust slammed the arched window open, nearly tearing the lantern from Kiran's bruised fingers.

"Keep climbing!" Captain Dev roared above the storm.

When they finally shoved open the rooftop brass chamber, cold black waves slammed far below. Out in the pitch-dark bay, faint bobbing boat lights drifted dangerously closer to the razor reef.

Hands trembling, Kiran raised the lantern toward the center mirror. The copper feather scarcely flickered.

"Please," Kiran whispered, leaning his forehead gently against the cold glass. "I was scared of getting things wrong—I don't care if the bakery stays famous. Just help them get home."

Chapter 4: Dawn Over the Harbor

The moment Kiran let go of pride and fear, a blinding heartbeat of golden-crimson light erupted across the lantern glass. Magnified by the curved brass mirror, a glorious warm pillar of steady fire blazed miles across the black sea—cutting straight through rain and fog.

One by one, seven relieved horn blasts answered back from the safe harbor channel.

By sunrise, calm pale-pink waves lapped quietly beneath the tower. When Kiran opened the brass lantern, the phoenix feather had vanished cleanly into gentle sunlit ash—leaving behind only a tiny glowing coal resting softly in his palm.

High above the drying sails, a sweeping golden silhouette circled the lighthouse once in quiet, shimmering thanks before gliding smoothly beyond the clouds.

Back in Emberfall, Kiran returned that small ember carefully to the hearth of the corner bakery. Ever since, the ovens burn steady even on the coldest winter mornings—and nobody in town ever calls Kiran timid again.
""".trimIndent()

private val cloudCartographerContent = """
Chapter 1: Mapping What Won't Stay Still

Drawing maps of ordinary ground felt easy—rivers stayed faithful to their valleys, and stone mountains never woke up somewhere new on Tuesdays.

Mapping the Sky Archipelago was another challenge entirely. Every floating meadow, waterfall spire, and windmill islet drifted gently wherever the silver morning winds decided to nudge it.

Perched comfortably inside the wicker basket of his patched hot-air balloon, young cartographer Leo dipped his brass nib into lapis ink mixed with rainwater. Whenever sunlight struck his parchment, the delicate blue lines shimmered like moving currents.

"Squall, check the northern ridge!" Leo called to his sharp-eyed seagull scout riding the basket rim. "Did the sheep island float past the rainbow arch again?"

Squall let out a dramatic, bossy squawk, flapping lazily toward an uncharted bank of pearl-white fog.

Chapter 2: The Teacup Island

Curious, Leo adjusted the warm burner valve and steered gently into the drifting mist. When the fog parted, he nearly dropped his inkpot in astonishment.

Hovering quietly above a glowing silver vortex sat a tiny uncharted island shaped just like a teacup—complete with a crooked cottage, blue plum trees, and a girl waving frantically with a bright orange scarf.

Leo looped his rope securely around a stone chimney post and stepped carefully onto soft mossy grass.

"Finally!" laughed Nora, the young sky-gardener, dusting flower seeds off her overalls. "Three cartographers floated straight past my fogbank this month!"

"I've never seen this island on any scroll," Leo said, sketching rapidly as Squall investigated a bowl of dried berries. "Why does it stay still while every other island drifts?"

Nora's smile softened as she led him toward the edge of the meadow. "Because this is the anchor point. Wait until you see what the others are running from."

Chapter 3: The Storm Wall

Through Nora's spyglass, Leo spotted a towering indigo wall of thunderclouds circling slowly miles to the east—cracking faintly with purple lightning.

"Every autumn, that wall grows wider," Nora explained quietly. "Most sky-towns keep drifting farther apart to dodge it—except now they're losing sight of one another completely. Even the mail balloons can't find safe paths back to the mainland."

Leo stared closely at his own shimmering lapis parchment. As afternoon light tilted sharply across the woven lines, something extraordinary clicked in his mind.

"Nora... look!" he breathed, laying his translucent pages side by side. "When I drew each island over four seasons, they didn't scatter randomly! Every drift bends away from the eastern wind—pointing straight toward the same hidden gap beneath your teacup anchor."

Tracing a delicate curved arc through the clouds, Leo connected seven faint stone pillars floating silently beneath the mist.

"It's not empty sky," he whispered in awe. "It's an ancient broken stone bridge!"

Chapter 4: A Path Back Home

Before nightfall, Leo and Nora hoisted glowing orange lanterns high from the sky-gardener's plum trees while Squall carried tightly rolled lapis maps to every neighboring floating village.

By the autumn equinox, seven bright sky-towns steered carefully together toward the anchor point for the very first time in decades. Guided by Leo's sunlit blue map lines, brass winches gently aligned the hidden stone pillars—connecting the floating archipelago safely back across the storm wall to the warm valley mainland.

Leo finally retired his patched basket—well, mostly. Every morning he still launches with Squall beside the rim, laughing as Nora waves from her bridge-side orchard, reminding him that even the most restless skies always keep a path back home.
""".trimIndent()

private val mirrorBeneathLakeContent = """
Chapter 1: Stars Out of Sync

On ordinary evenings, Moonwell Lake lay quiet and dark, reflecting tall pine needles and wandering fireflies like a sleepy painting.

Only once every three years—on the night of the blue moon—did its surface turn so flawlessly still it resembled hammered silver. That was when older villagers stayed indoors behind closed curtains.

Sisters Tara and Mina, however, had never trusted rumors without checking carefully first. Slipping down the wooden dock in their painted rowboat, they dipped their oars gently without a splash.

"Look down, Tara," Mina breathed, gripping the edge of the boat.

Far below their reflection shimmered an unmistakable cluster of golden lantern towers—and the stars mirrored in the deep water blinked quietly out of rhythm with the real sky above.

Chapter 2: Two Paper Cranes

Tara carefully untied a crimson ribbon linked to a neatly folded white paper crane and lowered it cautiously onto the glassy water.

Where the paper wing kissed the surface, concentric golden rings fanned smoothly outward. Instead of sinking, the mirrored lake rippled softly like velvet silk, and a boy in a dark blue wooden boat rose silently right alongside theirs.

He wore a stitched silver scarf and clutched a crane folded from midnight-blue parchment.

"I didn't think anyone from the upper town remembered this dock," the boy smiled nervously. "I'm Arden."

"Tara—and this is Mina," Tara grinned, amazed. "Are you... living under the lake?"

"In the Echo Kingdom," Arden nodded quietly. "Everything kind your town forgets—old lullabies, promises, stories nobody tells anymore—drifts down here so it won't disappear forever."

His smile dimmed gently as he pointed back toward the distant stone bridges behind him. Two lantern arches had already faded pale and ghostly gray.

Chapter 3: The Fading Echo

"Why are they vanishing?" Mina asked worriedly.

"Because once a story stops being loved on *either* side, even the echo goes quiet," Arden replied softly. "Your town paved over the old storytelling tree last summer, and half the lanterns near our bridge flickered out before dawn."

Tara felt an unexpected tug in her chest. She remembered her late grandmother sitting beneath that huge banyan tree every evening, weaving folktales while neighbors traded spiced tea. Everyone had grown so busy since then that nobody visited the square anymore.

"We can't leave your bridges dark," Tara said firmly, exchanging her white paper crane gently for Arden's midnight-blue one.

"Wait—the moon is already sinking!" Mina warned as the silver sheen began trembling back toward ordinary water ripples.

"Listen for us at the next blue moon!" Tara promised quickly before the twin boat drifted safely back down into quiet starlight. "We'll make your town glow again!"

Chapter 4: A Bridge of Two Worlds

Before the week ended, Tara and Mina hung their midnight-blue crane proudly inside the village library and pinned handwritten posters around the marketplace inviting everyone—young and old—to a Friday Night Lantern Story Circle beside Moonwell Lake.

At first only six curious neighbors came. Within a month, the entire shoreline glowed warmly with homemade paper lanterns, steaming cups of tea, and grandparents eagerly retelling stories nobody had heard in twenty years.

Three years later, when the next blue moon rose clear above the pines, the sisters rowed back out across the mirror surface. Waiting eagerly beside the golden ripples was Arden—grinning wide beside a dazzling twin harbor bursting with thousands of glowing lantern arches.

Some worlds are divided only by forgetting; all it takes to rebuild the bridge is choosing to remember.
""".trimIndent()

private val knightPaperSwordContent = """
Chapter 1: Steel Shields and Origami

Across the bustling stone courtyard of Crestvale Castle, young squires grunted under heavy iron shields and clashed blunt steel swords from sunrise until dusk.

Page Sam, however, sat quietly on the sunny fountain ledge folding crisp square sheets of cream parchment into tiny leaping frogs, sailing boats, and—his proudest creation—one remarkably neat origami sword tied neatly to his cloth belt.

"Watch out, everyone!" senior squire Gareth mocked loudly, wiping sweat off his jaw. "Don't let Sam give the bandits a paper cut!"

The whole courtyard roared with laughter. Sam simply flushed, tucked the crisp paper blade securely back inside his sash, and finished folding a little dragon whose wings actually flapped when you pulled its tail.

"Laugh all you like," Sam muttered calmly to himself. "Steel never solved a single riddle."

Chapter 2: The Locked Pass

Two mornings later, alarm bells clanged loudly down the valley road. Panic swept the royal courtyard: a massive mountain giant named Granit had planted both boulder-sized boots across the narrow stone bridge leading into the kingdom's grain pass.

Dressed in shiny full armor, Gareth volunteered instantly, hauling a gleaming broadsword onto his horse. Sam quietly packed a spare bundle of parchment sheets and jogged far behind carrying the squires' water flasks.

When they reached the misty ravine, Granit sat humming softly while balancing mossy rocks atop his knee.

"Iron swords?" Granit boomed, narrowing his eyes playfully toward Gareth's gleaming belt. "Pass rule is simple! No iron crosses my bridge. Answer three honest riddles instead—or turn back hungry!"

Gareth scowled, stepped forward loudly, and swung his broadsword recklessly against the mossy railing. A gentle shimmer deflected the steel cleanly backward—sending Gareth tumbling straight into a patch of damp clover with his helmet crooked over his nose.

Granit sighed, shoulders slumping slightly. "Every year, more swinging. Never a decent conversation."

Chapter 3: Three Riddles on the Bridge

Before Gareth could pick up his shield again, Sam stepped calmly onto the stone arch—hands empty except for his neat folded paper blade.

"Sir Granit," Sam called politely, bowing low. "No iron here—only parchment. May I try your riddles?"

The mountain giant leaned down curiously, eyebrows lifting high like grassy ridges. "Very well, little page. First: *I speak without a mouth and hear without ears. I have nobody, yet I come alive with wind. What am I?*"

"An echo," Sam answered promptly, smiling as his own voice bounded cheerfully back off the valley cliffs.

Granit chuckled, sending tiny pebbles hopping playfully down the path. "Sharp ears! Second: *The more of me there is, the less you see.*"

Sam glanced softly toward the gathering canyon shadows. "Darkness."

"Hm!" Granit murmured, genuinely delighted now. "Last riddle—my hardest: *What can you hold in your left hand, but never in your right?*"

Gareth whispered frantically from behind a bush, "A shield! A lantern!"

Sam simply smiled, lifted his left palm lightly, and touched his opposite arm. "My right elbow!"

Chapter 4: The Dragon That Flapped

For a breathless instant, the giant froze—then burst into booming laughter so warm it shook pine needles clean off three cliffsides!

"Ninety knights!" Granit cheered, wiping a happy tear away with one huge thumb. "Ninety knights brought swords, and not one of them paused long enough to laugh!"

He shifted gently aside, leaving the stone bridge wide open for passing grain wagons. As Gareth slowly climbed up, red-faced with embarrassed respect, Sam reached gently inside his pouch and set his finest folded cream-paper dragon carefully across Granit's palm.

"Pull the tail softly," Sam grinned.

Granit tugged it carefully with two giant fingertips—and gasped like a thrilled child as the tiny parchment wings fluttered cheerfully against the mountain breeze.

"Nobody has ever given me a gift before," the giant whispered softly. "I only set the riddle rule because the bridge gets terribly quiet up here."

From that afternoon onward, Crestvale celebrated every harvest by leaving fresh folded paper animals along the mossy bridge railing—and nobody ever teased Page Sam about his paper sword again.
""".trimIndent()

private val starryNightStory = Story(
    id = 1,
    title = "The Starry Night Kingdom",
    author = AUTHOR_NAME,
    category = "Fantasy",
    readTime = "8 min read",
    rating = 4.9f,
    summary = "A young princess climbs a shimmering stardust staircase to uncover why the kingdom's constellations are fading—and learns what truly keeps the stars shining.",
    content = starryNightKingdomContent,
    emoji = "✨",
    primaryColor = Color(0xFF3F51B5),
    secondaryColor = Color(0xFF7986CB)
)

private val clockworkPrincessStory = Story(
    id = 5,
    title = "The Clockwork Princess",
    author = AUTHOR_NAME,
    category = "Fantasy",
    readTime = "9 min read",
    rating = 4.9f,
    summary = "When a jealous rival sabotages her crystal-winged hummingbird before the Grand Exhibition, Princess Anshika uncovers a secret that wakes spring blossoms across Clockwork City.",
    content = clockworkPrincessContent,
    emoji = "⚙️",
    primaryColor = Color(0xFFE65100),
    secondaryColor = Color(0xFFFFB74D)
)

val sampleStories = listOf(
    starryNightStory,
    Story(
        id = 2,
        title = "The Secret Garden of Whispers",
        author = AUTHOR_NAME,
        category = "Magic",
        readTime = "7 min read",
        rating = 4.8f,
        summary = "Anshika discovers a golden acorn unlocking a forgotten singing garden—and learns why sharing its beauty is the only way to save it from frost.",
        content = secretGardenContent,
        emoji = "🌸",
        primaryColor = Color(0xFF2E7D32),
        secondaryColor = Color(0xFF81C784)
    ),
    Story(
        id = 3,
        title = "The Little Dragon Who Loved Tea",
        author = AUTHOR_NAME,
        category = "Adventure",
        readTime = "8 min read",
        rating = 4.7f,
        summary = "Gentle dragon Pyro prefers chamomile tea and scones to roaring fire—until a stormy night forces him to step bravely between fearful villagers and a grumpy elder dragon.",
        content = dragonTeaContent,
        emoji = "🐉",
        primaryColor = Color(0xFFD81B60),
        secondaryColor = Color(0xFFF48FB1)
    ),
    Story(
        id = 4,
        title = "A Journey Through the Starlight",
        author = AUTHOR_NAME,
        category = "Bedtime",
        readTime = "6 min read",
        rating = 5.0f,
        summary = "Sail across the Milky Way aboard the cloud-carved Dream Ship to help a shy little comet discover where glowing starlight goes after dawn.",
        content = journeyThroughStarlightContent,
        emoji = "🌙",
        primaryColor = Color(0xFF512DA8),
        secondaryColor = Color(0xFFB39DDB)
    ),
    clockworkPrincessStory,
    Story(
        id = 6,
        title = "Anshika – The Friendship",
        author = AUTHOR_NAME,
        category = "Friendship",
        readTime = "12 min read",
        rating = 5.0f,
        summary = "From two mismatched umbrellas on a rainy morning to a painful misunderstanding, an unspoken sacrifice, and a promise that survives miles and years—a heartfelt tale of true friendship.",
        content = anshikaTheFriendshipContent,
        emoji = "💛",
        primaryColor = Color(0xFFAD1457),
        secondaryColor = Color(0xFFF06292)
    )
)

val fantasyStories = listOf(
    starryNightStory.copy(id = 101),
    clockworkPrincessStory.copy(id = 102),
    Story(
        id = 103,
        title = "The Glass Forest of Eldermere",
        author = AUTHOR_NAME,
        category = "Fantasy",
        readTime = "8 min read",
        rating = 4.8f,
        summary = "Inside a crystal forest where trees chime only for the truth, young courier Mira discovers an old broken promise keeping her village locked in frost.",
        content = glassForestContent,
        emoji = "🌳",
        primaryColor = Color(0xFF00695C),
        secondaryColor = Color(0xFF4DB6AC)
    ),
    Story(
        id = 104,
        title = "The Phoenix's Last Feather",
        author = AUTHOR_NAME,
        category = "Fantasy",
        readTime = "8 min read",
        rating = 4.9f,
        summary = "A timid baker's apprentice finds a glowing crimson feather—and must risk sharing its waning magic during a fierce storm to save seven lost ships.",
        content = phoenixFeatherContent,
        emoji = "🔥",
        primaryColor = Color(0xFFC62828),
        secondaryColor = Color(0xFFFF8A65)
    ),
    Story(
        id = 105,
        title = "The Cloud Cartographer",
        author = AUTHOR_NAME,
        category = "Fantasy",
        readTime = "8 min read",
        rating = 4.7f,
        summary = "A sky-mapping boy discovers a teacup-shaped anchor island and realizes his shimmering lapis drawings hide a forgotten bridge back home.",
        content = cloudCartographerContent,
        emoji = "☁️",
        primaryColor = Color(0xFF0277BD),
        secondaryColor = Color(0xFF4FC3F7)
    ),
    Story(
        id = 106,
        title = "The Mirror Beneath the Lake",
        author = AUTHOR_NAME,
        category = "Fantasy",
        readTime = "9 min read",
        rating = 5.0f,
        summary = "Under the blue moon, two sisters uncover a twin kingdom beneath Moonwell Lake that slowly fades whenever people stop remembering old stories.",
        content = mirrorBeneathLakeContent,
        emoji = "🪞",
        primaryColor = Color(0xFF6A1B9A),
        secondaryColor = Color(0xFFBA68C8)
    ),
    Story(
        id = 107,
        title = "The Knight of the Paper Sword",
        author = AUTHOR_NAME,
        category = "Fantasy",
        readTime = "7 min read",
        rating = 4.8f,
        summary = "When iron swords fail against a lonely mountain giant's riddle-guarded bridge, a mocked page wins passage—and friendship—with wit and an origami blade.",
        content = knightPaperSwordContent,
        emoji = "🗡️",
        primaryColor = Color(0xFF4527A0),
        secondaryColor = Color(0xFF9575CD)
    )
)

private val italicPattern = Regex("\\*([^*]+)\\*")

@Composable
fun StoryContentView(content: String, modifier: Modifier = Modifier) {
    val blocks = content.split("\n\n").map { it.trim() }.filter { it.isNotEmpty() }
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        blocks.forEachIndexed { index, block ->
            if (block.startsWith("Chapter ")) {
                Text(
                    text = block,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = if (index == 0) 0.dp else 12.dp, bottom = 2.dp)
                )
            } else {
                val formatted = buildAnnotatedString {
                    var cursor = 0
                    for (match in italicPattern.findAll(block)) {
                        append(block.substring(cursor, match.range.first))
                        val start = length
                        append(match.groupValues[1])
                        addStyle(
                            style = SpanStyle(fontStyle = FontStyle.Italic),
                            start = start,
                            end = length
                        )
                        cursor = match.range.last + 1
                    }
                    if (cursor < block.length) {
                        append(block.substring(cursor))
                    }
                }
                Text(
                    text = formatted,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 26.sp
                )
            }
        }
    }
}
