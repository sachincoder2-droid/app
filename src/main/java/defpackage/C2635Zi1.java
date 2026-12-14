package defpackage;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Zi1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2635Zi1 extends AbstractC6106mg3 {
    public boolean a;
    public final /* synthetic */ XO0 b;
    public final /* synthetic */ C2907aj1 c;

    public C2635Zi1(XO0 xo0, C2907aj1 c2907aj1) {
        this.b = xo0;
        this.c = c2907aj1;
    }

    @Override // defpackage.AbstractC6106mg3
    public final void e(HS2 hs2, int i, String str) {
        k(i, str, 0);
    }

    @Override // defpackage.AbstractC6106mg3
    public final void f(HS2 hs2, int i, String str) {
        ((C7098qO1) hs2).c(1000, null);
        k(i, str, 0);
    }

    @Override // defpackage.AbstractC6106mg3
    public final void g(HS2 hs2, Throwable th, GU1 gu1) {
        String message = th.getMessage();
        if (message == null) {
            message = "failure";
        }
        k(0, message, gu1 != null ? gu1.R : 0);
    }

    @Override // defpackage.AbstractC6106mg3
    public final void h(C7098qO1 c7098qO1, C1849Ru c1849Ru) {
        C2907aj1.a(this.c, c1849Ru.p());
    }

    @Override // defpackage.AbstractC6106mg3
    public final void i(C7098qO1 c7098qO1, String str) {
        C2907aj1.a(this.c, str);
    }

    @Override // defpackage.AbstractC6106mg3
    public final void j(HS2 hs2) throws JSONException {
        C4423gP0 c4423gP0 = AbstractC4691hP0.a;
        String strD = AbstractC4691hP0.d(this.b);
        C0764Hi1 c0764Hi1 = this.c.c;
        String strX = AbstractC5868ln2.X("models/", strD);
        c0764Hi1.getClass();
        if (!AbstractC8011tn2.o(strX)) {
            c0764Hi1.l = strX;
        }
        C2907aj1 c2907aj1 = this.c;
        Integer num = this.b.Q;
        c2907aj1.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectJ = AbstractC6079mb1.j("model", strD);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("responseModalities", new JSONArray().put("AUDIO"));
        if (num != null) {
            jSONObject2.put("thinkingConfig", new JSONObject().put("thinkingBudget", num.intValue()));
        }
        jSONObject2.put("speechConfig", new JSONObject().put("voiceConfig", new JSONObject().put("prebuiltVoiceConfig", new JSONObject().put("voiceName", c2907aj1.b))));
        jSONObjectJ.put("generationConfig", jSONObject2);
        jSONObjectJ.put("outputAudioTranscription", new JSONObject());
        jSONObjectJ.put("systemInstruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", c2907aj1.d))));
        ((C7098qO1) hs2).j(jSONObject.put("setup", jSONObjectJ).toString());
    }

    public final void k(int i, String str, int i2) {
        if (this.a) {
            return;
        }
        this.a = true;
        this.c.g = false;
        this.c.e = null;
        if (this.c.f) {
            return;
        }
        C0764Hi1 c0764Hi1 = this.c.c;
        C0140Bi1 c0140Bi1 = new C0140Bi1(i, i2, str, c0764Hi1.c.h0());
        c0764Hi1.k = c0140Bi1;
        c0764Hi1.i = true;
        c0764Hi1.c.j0(Boolean.FALSE);
        c0764Hi1.b.s(c0140Bi1);
    }
}
