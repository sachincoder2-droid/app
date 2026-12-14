package defpackage;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: Pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1613Pn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1613Pn(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1613Pn) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1613Pn(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        H53 h53 = C7398rW2.V;
        Context context = this.S;
        ArrayList<ZW> arrayListH = h53.n(context).h();
        if (arrayListH.isEmpty()) {
            return new C5451kE2(null, 0, "Nothing labelled yet — use the 👍/👎 buttons on the decision log first.");
        }
        try {
            File file = new File(context.getExternalFilesDir(null), "msa_corpus");
            file.mkdirs();
            File file2 = new File(file, "msa_labels.jsonl");
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2), SD.a), 8192);
            try {
                for (ZW zw : arrayListH) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", zw.b);
                    jSONObject.put("label", zw.r == EnumC3910eV.SHOULD_HAVE_RESPONDED ? 1 : 0);
                    jSONObject.put("action", zw.d.name());
                    jSONObject.put("p_direct", zw.e);
                    jSONObject.put("alpha", zw.f);
                    jSONObject.put("p_final", zw.g);
                    jSONObject.put("tau_high", zw.h);
                    jSONObject.put("engagement", zw.i);
                    jSONObject.put("regime", zw.c);
                    jSONObject.put("name_score", zw.k);
                    jSONObject.put("is_owner", zw.j);
                    jSONObject.put("duration_ms", zw.l);
                    jSONObject.put("hard_open", zw.m);
                    jSONObject.put("scorer", zw.o);
                    bufferedWriter.append((CharSequence) jSONObject.toString()).append('\n');
                }
                AbstractC8254uh3.a(bufferedWriter, null);
                arrayListH.size();
                file2.getAbsolutePath();
                return new C5451kE2(file2, arrayListH.size(), null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(bufferedWriter, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            String message = th3.getMessage();
            if (message == null) {
                message = "Export failed";
            }
            return new C5451kE2(null, 0, message);
        }
    }
}
