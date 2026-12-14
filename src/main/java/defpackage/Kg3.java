package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.File;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class Kg3 {
    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-847355823);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C7204qm2 c7204qm2 = AndroidCompositionLocals_androidKt.b;
            Context applicationContext = ((Context) c7639sQ.l(c7204qm2)).getApplicationContext();
            c7639sQ.b0(-1210419103);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            A03.e(c7639sQ, new EV1(null, interfaceC6123mk1, applicationContext), UG2.a);
            if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C6233n91(i, 11);
                    return;
                }
                return;
            }
            AbstractC4743hb3.b(d.d(C2527Yh1.b, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(1273664513, c7639sQ, new C0858Ig((Object) applicationContext, c7639sQ.l(c7204qm2), interfaceC6123mk1, 20, false)), c7639sQ, 12582918, 126);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C6233n91(i, 12);
        }
    }

    public static final void c(Context context) {
        Map mapSingletonMap;
        if (context.getDatabasePath("androidx.work.workdb").exists()) {
            Ki3 ki3W = Ki3.w();
            String[] strArr = XV2.a;
            ki3W.getClass();
            File databasePath = context.getDatabasePath("androidx.work.workdb");
            File file = new File(C2613Zd.a.a(context), "androidx.work.workdb");
            String[] strArr2 = XV2.a;
            int iF = PU0.f(strArr2.length);
            if (iF < 16) {
                iF = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
            for (String str : strArr2) {
                linkedHashMap.put(new File(databasePath.getPath() + str), new File(file.getPath() + str));
            }
            C5911ly1 c5911ly1 = new C5911ly1(databasePath, file);
            boolean zIsEmpty = linkedHashMap.isEmpty();
            Object obj = c5911ly1.P;
            Object obj2 = c5911ly1.O;
            if (zIsEmpty) {
                mapSingletonMap = Collections.singletonMap(obj2, obj);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put(obj2, obj);
                mapSingletonMap = linkedHashMap2;
            }
            for (Map.Entry entry : mapSingletonMap.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        Ki3 ki3W2 = Ki3.w();
                        String[] strArr3 = XV2.a;
                        file3.toString();
                        ki3W2.getClass();
                    }
                    if (file2.renameTo(file3)) {
                        file2.toString();
                        file3.toString();
                    } else {
                        file2.toString();
                        file3.toString();
                    }
                    Ki3 ki3W3 = Ki3.w();
                    String[] strArr4 = XV2.a;
                    ki3W3.getClass();
                }
            }
        }
    }

    public abstract List b(String str, List list);
}
