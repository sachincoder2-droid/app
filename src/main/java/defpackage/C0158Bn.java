package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0158Bn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0158Bn(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0158Bn) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0158Bn c0158Bn = new C0158Bn(interfaceC4174fU, this.T, this.U);
        c0158Bn.S = obj;
        return c0158Bn;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[Catch: all -> 0x00c8, TryCatch #2 {all -> 0x00c8, blocks: (B:35:0x009b, B:37:0x00a1, B:38:0x00a4), top: B:50:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        byte[] bArr;
        C6613ob c6613obA;
        Bitmap bitmapDecodeByteArray;
        File parentFile;
        C6026mO1 c6026mO1;
        Gg3.i(obj);
        ConcurrentHashMap concurrentHashMap = C0262Cn.a;
        File file = new File(this.T.getCacheDir(), "avatar_posters");
        StringBuilder sb = new StringBuilder();
        String str = this.U;
        File file2 = new File(file, NK.h(sb, str, ".png"));
        C6613ob c6613obA2 = C0262Cn.a(file2);
        if (c6613obA2 != null) {
            C0262Cn.a.put(str, c6613obA2);
            return c6613obA2;
        }
        try {
            C4273fq1 c4273fq1 = (C4273fq1) C0262Cn.c.getValue();
            KT1 kt1 = new KT1();
            kt1.f("https://getmaya.online/avatar/_posters/" + str + ".png");
            GU1 gu1F = c4273fq1.b(kt1.a()).f();
            try {
                if (gu1F.R != 404) {
                    if (gu1F.c() && (c6026mO1 = gu1F.U) != null) {
                        nu1 = c6026mO1.d();
                    }
                    AbstractC8254uh3.a(gu1F, null);
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    bArr = (byte[]) nu1;
                    if (bArr == null) {
                        return null;
                    }
                    try {
                        parentFile = file2.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        File file3 = new File(file2.getParentFile(), file2.getName() + ".tmp");
                        AbstractC3946ed0.p(file3, bArr);
                        file3.renameTo(file2);
                    } catch (Throwable unused) {
                    }
                    c6613obA = C0262Cn.a(file2);
                    if (c6613obA != null) {
                        C0262Cn.a.put(str, c6613obA);
                        return c6613obA;
                    }
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                    if (bitmapDecodeByteArray != null) {
                        return null;
                    }
                    C6613ob c6613ob = new C6613ob(bitmapDecodeByteArray);
                    C0262Cn.a.put(str, c6613ob);
                    return c6613ob;
                }
                C0262Cn.b.add(str);
                nu1 = null;
                AbstractC8254uh3.a(gu1F, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        bArr = (byte[]) nu1;
        if (bArr == null) {
            return null;
        }
        parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file4 = new File(file2.getParentFile(), file2.getName() + ".tmp");
        AbstractC3946ed0.p(file4, bArr);
        file4.renameTo(file2);
        c6613obA = C0262Cn.a(file2);
        if (c6613obA != null) {
            C0262Cn.a.put(str, c6613obA);
            return c6613obA;
        }
        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        if (bitmapDecodeByteArray != null) {
            return null;
        }
        C6613ob c6613ob2 = new C6613ob(bitmapDecodeByteArray);
        C0262Cn.a.put(str, c6613ob2);
        return c6613ob2;
    }
}
