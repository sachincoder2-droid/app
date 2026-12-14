package defpackage;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Rn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1821Rn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1821Rn(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1821Rn) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1821Rn(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List<ZW> listL0;
        Gg3.i(obj);
        H53 h53 = C7398rW2.V;
        Context context = this.S;
        C7398rW2 c7398rW2N = h53.n(context);
        synchronized (c7398rW2N.Q) {
            listL0 = AbstractC6552oM.l0(new YU1(c7398rW2N.H()), 200);
        }
        if (listL0.isEmpty()) {
            return new C5451kE2(null, 0, "No decisions recorded yet.");
        }
        try {
            File file = new File(context.getExternalFilesDir(null), "msa_corpus");
            file.mkdirs();
            File file2 = new File(file, "msa_decisions.csv");
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2), SD.a), 8192);
            try {
                bufferedWriter.append((CharSequence) "time,action,p_direct,alpha,p_final,tau_high,engagement,regime,name_score,is_owner,hard_open,duration_ms,gist,scorer,reason").append('\n');
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.US);
                for (ZW zw : listL0) {
                    bufferedWriter.append((CharSequence) AbstractC6552oM.Q(AbstractC6820pM.i(simpleDateFormat.format(new Date(zw.b)), zw.d.name(), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.e)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.f)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.g)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.h)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.i)}, 1)), zw.c, String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.k)}, 1)), String.valueOf(zw.j), String.valueOf(zw.m), String.valueOf(zw.l), String.valueOf(zw.n), zw.o, "\"" + AbstractC8011tn2.r(zw.p, "\"", "\"\"", false) + "\""), ",", null, null, null, 62)).append('\n');
                }
                AbstractC8254uh3.a(bufferedWriter, null);
                return new C5451kE2(file2, listL0.size(), null);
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
                message = "Dump failed";
            }
            return new C5451kE2(null, 0, message);
        }
    }
}
