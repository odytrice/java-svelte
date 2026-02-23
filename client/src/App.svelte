<script lang="ts">
  import svelteLogo from "./assets/svelte.svg";
  import Counter from "./lib/Counter.svelte";

  let message = $state("");

  async function loadMessage() {
    let response = await fetch("/api/hello");
    let data = (await response.json()) as Server.Message;
    message = data.text;
  }

  loadMessage();
</script>

<main>
  <div class="logos">
    <a href="https://dev.java" target="_blank" rel="noreferrer">
      <img src="/java.svg" class="logo java" alt="Java Logo" />
    </a>
    <img src="/plus.svg" class="plus" alt="Plus" />
    <a href="https://svelte.dev" target="_blank" rel="noreferrer">
      <img src={svelteLogo} class="logo svelte" alt="Svelte Logo" />
    </a>
  </div>
  <h1>{message}</h1>
  <div class="card"><Counter /></div>
  <p class="read-the-docs">Click on the Java and Svelte logos to learn more</p>
</main>
