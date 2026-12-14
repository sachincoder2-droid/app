package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class NU2 implements InterfaceC3035bC2 {
    public static final SimpleDateFormat c = new SimpleDateFormat("dd MMM, EEE HH:mm", Locale.US);
    public final Context a;
    public final List b = AbstractC6820pM.i("read_page", "recall_episodes", "note_outcome", "list_procedures", "forget_procedure");

    public NU2(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new MU2(str, this, jSONObject, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC0450Ei.A(new JSONObject[]{!(C7398rW2.X.l(this.a).G().isEmpty() ^ true) ? null : C7854tC2.a("read_page"), C7854tC2.a("recall_episodes"), C7854tC2.a("note_outcome"), C7854tC2.a("list_procedures"), C7854tC2.a("forget_procedure")});
    }
}
