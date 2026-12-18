package com.company.team.project.common.core

/**
 * Kind of output produced by [formatOutput].
 */
enum class OutputType {

	/**
	 * Plain text, one entry per line.
	 */
	PLAIN,

	/**
	 * A responsive HTML fragment rendered by a browser.
	 */
	BROWSER,

	/**
	 * A terminal banner with the entries centered for the width of the terminal.
	 */
	TERMINAL,
}

/**
 * Package prefix removed from the identifiers before printing them, so the output shows the position
 * of each node inside the universal hierarchy.
 */
const val universalBasePackage: String = "com.company.team.project."

/**
 * Formats the identifiers of the universal hierarchy to be printed on a screen.
 *
 * @param input identifiers of the nodes of the hierarchy.
 * @param outputType kind of output to produce.
 * @param width width of the terminal, used only by [OutputType.TERMINAL].
 */
fun formatOutput(
	input: Collection<String>?,
	outputType: OutputType = OutputType.PLAIN,
	width: Int = 0,
): String {
	val entries = input.orEmpty()
		.distinct()
		.sorted()
		.map { identifier -> identifier.removePrefix(universalBasePackage) }

	return when (outputType) {
		OutputType.PLAIN -> entries.joinToString("\n")
		OutputType.BROWSER -> formatBrowserOutput(entries)
		OutputType.TERMINAL -> formatTerminalOutput(entries, width)
	}
}

/**
 * Wraps the content of a browser output into a complete HTML document, ready to be served on its own.
 *
 * @param content markup produced by [formatOutput] with [OutputType.BROWSER].
 * @param title title of the document.
 */
fun formatHtmlDocument(content: String, title: String): String = """
<!DOCTYPE html>
<html lang="en">
	<head>
		<meta charset="utf-8">
		<meta name="viewport" content="width=device-width, initial-scale=1">
		<title>$title</title>
	</head>
	<body>
$content
	</body>
</html>
""".trim()

/**
 * Centers a string for the given width, without padding when the string is wider than the width.
 */
fun centerString(string: String, width: Int): String {
	val paddingLength = ((width - string.length) / 2).coerceAtLeast(0)

	return " ".repeat(paddingLength) + string
}

/**
 * Style sheet shared by every browser output of the universal project.
 */
const val universalExampleStyleSheet: String = """
:root {
	color-scheme: dark light;
	--universal-example-background: #06080c;
	--universal-example-surface: #111a24;
	--universal-example-border: #1f2c3a;
	--universal-example-foreground: #f4f7fb;
	--universal-example-muted: #9fb3c8;
	--universal-example-accent: #00c853;
}

* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

html,
body {
	background: var(--universal-example-background);
	color: var(--universal-example-foreground);
	font-family: system-ui, -apple-system, "Segoe UI", Roboto, Ubuntu, sans-serif;
	font-size: clamp(0.875rem, 0.6rem + 0.6vw, 1.125rem);
	line-height: 1.5;
}

.universal-example {
	display: flex;
	flex-direction: column;
	gap: clamp(1rem, 2.5vw, 2.5rem);
	width: 100%;
	max-width: 80rem;
	min-height: 100vh;
	min-height: 100dvh;
	margin: 0 auto;
	padding: clamp(0.75rem, 3vw, 3rem);
}

.universal-example__header {
	display: flex;
	flex-direction: column;
	align-items: center;
	gap: clamp(0.25rem, 1vw, 0.75rem);
	text-align: center;
}

.universal-example__title {
	font-size: clamp(1.5rem, 1rem + 3vw, 3rem);
	font-weight: 700;
	letter-spacing: -0.02em;
}

.universal-example__subtitle {
	color: var(--universal-example-muted);
	font-size: clamp(0.875rem, 0.75rem + 0.75vw, 1.25rem);
}

.universal-example__section-title {
	padding-bottom: clamp(0.25rem, 1vw, 0.5rem);
	border-bottom: 2px solid var(--universal-example-accent);
	font-size: clamp(1rem, 0.85rem + 1vw, 1.5rem);
	font-weight: 600;
}

.universal-example__entries {
	display: grid;
	gap: clamp(0.5rem, 1.5vw, 1rem);
	grid-template-columns: repeat(auto-fit, minmax(min(100%, 18rem), 1fr));
	list-style: none;
}

.universal-example__entry {
	padding: clamp(0.5rem, 1.5vw, 1rem);
	border: 1px solid var(--universal-example-border);
	border-radius: 0.5rem;
	background: var(--universal-example-surface);
	font-family: ui-monospace, SFMono-Regular, "SF Mono", Menlo, Consolas, monospace;
	font-size: clamp(0.75rem, 0.65rem + 0.4vw, 1rem);
	overflow-wrap: anywhere;
}

@media (orientation: landscape) and (max-height: 30rem) {
	.universal-example {
		gap: clamp(0.5rem, 2vh, 1rem);
		padding: clamp(0.5rem, 2vh, 1.5rem);
	}

	.universal-example__title {
		font-size: clamp(1.25rem, 1rem + 2vh, 2rem);
	}
}
"""

/**
 * Markup of a browser output, without its style sheet, so a component can render the same markup.
 *
 * @param input identifiers of the nodes of the hierarchy.
 */
fun formatBrowserMarkup(input: Collection<String>?): String {
	val entries = input.orEmpty()
		.distinct()
		.sorted()
		.map { identifier -> identifier.removePrefix(universalBasePackage) }

	val listItems = entries.joinToString("\n") { entry ->
		"\t\t\t<li class=\"universal-example__entry\">$entry</li>"
	}

	return """
<div class="universal-example">
	<header class="universal-example__header">
		<h1 class="universal-example__title">Universal Kotlin</h1>
		<p class="universal-example__subtitle">One language to rule them all!</p>
	</header>

	<section class="universal-example__section">
		<h2 class="universal-example__section-title">Modules</h2>

		<ul class="universal-example__entries">
$listItems
		</ul>
	</section>
</div>
	""".trimIndent()
}

/**
 * Formats the entries as a responsive HTML fragment: one column on mobile devices, as many columns as
 * the screen fits on tablets, laptops, desktops and televisions.
 */
private fun formatBrowserOutput(entries: List<String>): String {
	return "<style>\n$universalExampleStyleSheet\n</style>\n\n" + formatBrowserMarkup(entries)
}


/**
 * Formats the entries as a terminal banner, centering the entries for the width of the terminal.
 */
private fun formatTerminalOutput(entries: List<String>, width: Int): String {
	val paddingLength = ((width - terminalBannerWidth) / 2).coerceAtLeast(0)
	val padding = " ".repeat(paddingLength)

	val banner = terminalBanner
		.split("\n")
		.joinToString("\n$padding")

	val output = StringBuilder()

	output.append(padding).append(banner).append("\n\n\n")
	output.append(centerString("One language to rule them all!", width)).append("\n\n\n\n")
	output.append(centerString("Modules", width)).append("\n\n")

	entries.forEach { entry ->
		output.append(centerString(entry, width)).append("\n")
	}

	return output.toString().trimEnd()
}

/**
 * Width of the terminal banner, used to center it.
 */
private const val terminalBannerWidth: Int = 117

/**
 * Banner printed by the terminal applications.
 */
private val terminalBanner: String = """
   /  /\         /  /\           ___         ___          /  /\         /  /\         /  /\         /  /\         /  /\
   /  /:/        /  /::|         /__/\       /  /\        /  /::\       /  /::\       /  /::\       /  /::\       /  /:/
  /  /:/        /  /:|:|         \__\:\     /  /:/       /  /:/\:\     /  /:/\:\     /__/:/\:\     /  /:/\:\     /  /:/
 /  /:/        /  /:/|:|__       /  /::\   /  /:/       /  /::\ \:\   /  /::\ \:\   _\_ \:\ \:\   /  /::\ \:\   /  /:/
/__/:/     /\ /__/:/ |:| /\   __/  /:/\/  /__/:/  ___  /__/:/\:\ \:\ /__/:/\:\_\:\ /__/\ \:\ \:\ /__/:/\:\_\:\ /__/:/
\  \:\    /:/ \__\/  |:|/:/  /__/\/:/~~   |  |:| /  /\ \  \:\ \:\_\/ \__\/~|::\/:/ \  \:\ \:\_\/ \__\/  \:\/:/ \  \:\
 \  \:\  /:/      |  |:/:/   \  \::/      |  |:|/  /:/  \  \:\ \:\      |  |:|::/   \  \:\_\:\        \__\::/   \  \:\
  \  \:\/:/       |__|::/     \  \:\      |__|:|__/:/    \  \:\_\/      |  |:|\/     \  \:\/:/        /  /:/     \  \:\
   \  \::/        /__/:/       \__\/       \__\::::/      \  \:\        |__|:|~       \  \::/        /__/:/       \  \:\
    \__\/         \__\/                        ~~~~        \__\/         \__\|         \__\/         \__\/         \__\/
                          ___           ___                         ___                    ___
                         /  /\         /  /\          ___          /  /\       ___        /  /\
                        /  /:/        /  /::\        /__/\        /  /:/      /__/\      /  /::|
                       /  /:/        /  /:/\:\       \  \:\      /  /:/       \__\:\    /  /:|:|
                      /  /::\____   /  /:/  \:\       \__\:\    /  /:/        /  /::\  /  /:/|:|__
                     /__/:/\:::::\ /__/:/ \__\:\      /  /::\  /__/:/      __/  /:/\/ /__/:/ |:| /\
                     \__\/~|:|~~~~ \  \:\ /  /:/     /  /:/\:\ \  \:\     /__/\/:/~~  \__\/  |:|/:/
                        |  |:|      \  \:\  /:/     /  /:/__\/  \  \:\    \  \::/         |  |:/:/
                        |  |:|       \  \:\/:/     /__/:/        \  \:\    \  \:\         |__|::/
                        |__|:|        \  \::/      \__\/          \  \:\    \__\/         /__/:/
                         \__\|         \__\/                       \__\/                  \__\/
""".trimEnd('\n')
