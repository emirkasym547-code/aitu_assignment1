const readline = require("readline");
const rl = readline.createInterface({ input: process.stdin, output: process.stdout });
let calls = 0;

function sumDigits(n, b) {
    calls++;
    if (n < 0) n = -n;
    if (n < b) return n;
    return (n % b) + sumDigits(Math.floor(n / b), b);
}

rl.question("", (line) => {
        const [n, b] = line.trim().split(/\s+/).map(Number);
  console.log(sumDigits(n, b), "calls:", calls);
        rl.close();
});