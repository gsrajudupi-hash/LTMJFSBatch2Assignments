// Simulates a delayed banking service response
export function simulateBankingRequest(data) {

    return new Promise((resolve) => {

        setTimeout(() => {
            resolve(data);
        }, 800);

    });
}