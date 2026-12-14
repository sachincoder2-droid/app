package defpackage;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: bd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3144bd0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3679dd0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3144bd0(C3679dd0 c3679dd0, String str, String str2, String str3, String str4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c3679dd0;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.W = str4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3144bd0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3144bd0(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        C3679dd0 c3679dd0 = this.S;
        if (AbstractC8011tn2.o(c3679dd0.a)) {
            return new C2194Vc0("Gemini API key missing — add it in Settings > Advanced.");
        }
        String str = this.T;
        if (AbstractC8011tn2.o(str)) {
            return new C2194Vc0("Bhejne ke liye kuch likha hi nahi hai.");
        }
        StringBuilder sb = new StringBuilder("RECIPIENT LANGUAGE: ");
        sb.append(this.U);
        sb.append("\nOWNER LANGUAGE: ");
        sb.append(this.V);
        sb.append('\n');
        String str2 = this.W;
        if (!AbstractC8011tn2.o(str2)) {
            sb.append("\nThe conversation so far (oldest first):\n");
            sb.append(str2);
            sb.append('\n');
        }
        String strI = AbstractC1329Mu.i("\nThe owner wants to say this:\n", str, "\n\nAnswer with the two labelled lines and nothing else.", sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", "You are a translation engine for a message the owner is about to send to another person. You are NOT a chat assistant: never greet, never comment, never answer the owner, never add anything they did not say.\n\nReply with exactly these two labelled lines:\n\nREPLY: <the owner's message, written in the RECIPIENT LANGUAGE>\nBACK: <what REPLY literally says, written in the OWNER LANGUAGE>\n\nRules:\n- Write REPLY in the owner's own voice, first person, as if they typed it themselves. Never write about them in the third person.\n- Keep their meaning, tone and level of politeness. Do not make a blunt message formal or a warm one flat. Do not add greetings or sign-offs they did not say.\n- Names, numbers, dates, times, amounts and places must survive exactly.\n- BACK must be produced by translating REPLY back. It is the owner's ONLY way to check a message they cannot read, so it must never be a copy of what they typed — if REPLY drifted, BACK has to show that.\n- Use the conversation so far to resolve a short reply (\"haan, theek hai\") into something that answers what was actually asked.\n- No markdown, no code fences, no quotes around the values, and no lines outside those two labels."))));
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectJ = AbstractC6079mb1.j("role", "user");
        jSONObjectJ.put("parts", new JSONArray().put(new JSONObject().put("text", strI)));
        jSONObject.put("contents", jSONArray.put(jSONObjectJ));
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = AbstractC6820pM.i("HARM_CATEGORY_HARASSMENT", "HARM_CATEGORY_HATE_SPEECH", "HARM_CATEGORY_SEXUALLY_EXPLICIT", "HARM_CATEGORY_DANGEROUS_CONTENT").iterator();
        while (it.hasNext()) {
            jSONArray2.put(new JSONObject().put("category", (String) it.next()).put("threshold", "BLOCK_ONLY_HIGH"));
        }
        jSONObject.put("safetySettings", jSONArray2);
        jSONObject.put("generationConfig", new JSONObject().put("temperature", 0.2d).put("maxOutputTokens", 2048));
        return c3679dd0.a(jSONObject.toString(), false);
    }
}
