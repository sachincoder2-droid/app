package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: g90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4358g90 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4358g90(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4358g90) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4358g90(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean zO;
        Gg3.i(obj);
        Context context = this.S;
        synchronized (AbstractC4857i13.a) {
            try {
                File file = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file.mkdirs();
                File file2 = new File(file, "photos");
                file2.mkdirs();
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        file3.delete();
                    }
                }
                File file4 = new File(context.getApplicationContext().getFilesDir(), "face_lock");
                file4.mkdirs();
                zO = Bb3.o(new File(file4, "attempts.json"), AbstractC6106mg3.c(Q50.O));
            } catch (Throwable th) {
                throw th;
            }
        }
        return Boolean.valueOf(zO);
    }
}
