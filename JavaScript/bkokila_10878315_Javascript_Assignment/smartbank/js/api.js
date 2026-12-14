export async function loadSampleData()
{
    const response=await fetch('./data/customers.json');
    if(!response.ok)throw Error('Sample data unavailable');
    return response.json()
    }
    export const simulateService=(result,delay=300)=>new Promise(resolve=>setTimeout(()=>resolve(result),delay));
    export async function verifyAccount(accountNumber,accounts)
    {await simulateService(true);return accounts.find(a=>a.accountNumber===accountNumber&&a.status==='Active')||null}
