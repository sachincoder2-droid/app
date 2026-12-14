package defpackage;

/* JADX INFO: renamed from: uv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8308uv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8308uv(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8308uv) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8308uv c8308uv = new C8308uv(this.T, this.U, this.V, interfaceC4174fU);
        c8308uv.S = obj;
        return c8308uv;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        String str = this.T;
        String str2 = this.U;
        String str3 = this.V;
        try {
            C8844wv c8844wv = C8844wv.a;
            StringBuilder sb = new StringBuilder("A phone call is ringing");
            if (!AbstractC8011tn2.o(str2)) {
                AbstractC2951au1.i(" from \"", str2, "\"", sb);
            }
            sb.append(". The owner has just been told who is calling. Then this was heard near the phone, in Hinglish:\n\n\"");
            sb.append(AbstractC5868ln2.p0(240, str3));
            sb.append("\"\n\nDid the owner tell his assistant what to do with this call? Answer with exactly one word and nothing else:\nACCEPT - he wants the call answered\nREJECT - he wants it declined, cut, silenced or sent away (saying he is busy or will call back later counts)\nNONE - it is not an instruction about this call: he was talking to someone else, it is a television or another person, or it is unclear\n\nA name, a single word that is not an order, words in another language, or anything a person might say with no call in mind: NONE. If you are not sure, answer NONE.");
            nu1 = C8844wv.a(str, sb.toString());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
