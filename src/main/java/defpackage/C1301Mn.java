package defpackage;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Mn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1301Mn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ C8322uy1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1301Mn(Context context, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = interfaceC6123mk1;
        this.U = c8322uy1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1301Mn) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1301Mn(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        File file;
        int i;
        int i2;
        Object nu1;
        C6119mj1 c6119mj1;
        C4636hB1 c4636hB1;
        Gg3.i(obj);
        T42 t42 = U42.Companion;
        String str = (String) this.T.getValue();
        t42.getClass();
        C5048ij1 c5048ij1 = new C5048ij1(T42.a(str), this.U.h(), ((Boolean) this.V.getValue()).booleanValue(), ((Boolean) this.W.getValue()).booleanValue(), false, false, false, 192);
        Context context = this.S;
        String str2 = null;
        String str3 = "msa_corpus";
        File file2 = new File(context.getExternalFilesDir(null), "msa_corpus");
        file2.mkdirs();
        File[] fileArrListFiles = file2.listFiles(new TL(2));
        List listK = fileArrListFiles != null ? AbstractC0450Ei.K(fileArrListFiles, new BT(1)) : Q50.O;
        if (listK.isEmpty()) {
            File file3 = new File(context.getExternalFilesDir(null), "msa_corpus");
            file3.mkdirs();
            return new C3375cV(0, 0, 0, 0, 0, null, AbstractC1329Mu.h("No .wav files in ", file3.getAbsolutePath()));
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (Object obj2 : listK) {
            int i6 = i4 + 1;
            if (i4 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            File file4 = (File) obj2;
            listK.size();
            file4.getName();
            try {
                nu1 = C1799Rh1.k(AbstractC3946ed0.k(file4));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = str2;
            }
            short[] sArr = (short[]) nu1;
            if (sArr == null || sArr.length == 0) {
                file4.getName();
            } else {
                C4636hB1 c4636hB2 = new C4636hB1(0, false);
                C5230jQ1 c5230jQ1 = new C5230jQ1();
                C6119mj1 c6119mj2 = c6119mj1;
                C6119mj1 c6119mj3 = new C6119mj1(context, c5048ij1, MP.m0, BQ.i0, BQ.j0, null, new A1(arrayList, file4, c5230jQ1, 14), c4636hB2, null, 544);
                try {
                    c6119mj2.e();
                    byte[] bArr = new byte[3200];
                    int i7 = 0;
                    while (true) {
                        int length = sArr.length;
                        c6119mj1 = c6119mj2;
                        c4636hB1 = c6119mj1.h;
                        if (i7 >= length) {
                            break;
                        }
                        try {
                            int iMin = Math.min(1600, sArr.length - i7);
                            for (int i8 = 0; i8 < iMin; i8++) {
                                short s = sArr[i7 + i8];
                                int i9 = i8 * 2;
                                bArr[i9] = (byte) (s & 255);
                                bArr[i9 + 1] = (byte) ((s >> 8) & 255);
                            }
                            int i10 = iMin * 2;
                            c4636hB1.f(i10, bArr);
                            C9610zl1 c9610zl1 = c6119mj1.z;
                            if (c9610zl1 != null) {
                                c9610zl1.a(i10, bArr);
                            }
                            C5332jn2 c5332jn2 = c6119mj1.A;
                            if (c5332jn2 != null) {
                                c5332jn2.c(i10, bArr);
                            }
                            i7 += iMin;
                            c6119mj2 = c6119mj1;
                        } catch (Throwable unused) {
                            try {
                                file4.getName();
                                c6119mj1.f();
                                i5 += c5230jQ1.O;
                                str3 = str3;
                                i4 = i6;
                                arrayList = arrayList;
                                str2 = null;
                            } catch (Throwable th2) {
                                c6119mj1.f();
                                throw th2;
                            }
                        }
                    }
                    byte[] bArr2 = new byte[32000];
                    c4636hB1.f(32000, bArr2);
                    C9610zl1 c9610zl2 = c6119mj1.z;
                    if (c9610zl2 != null) {
                        c9610zl2.a(32000, bArr2);
                    }
                    C5332jn2 c5332jn3 = c6119mj1.A;
                    if (c5332jn3 != null) {
                        c5332jn3.c(32000, bArr2);
                    }
                } catch (Throwable unused2) {
                    c6119mj1 = c6119mj2;
                }
                c6119mj1.f();
                i5 += c5230jQ1.O;
            }
            str3 = str3;
            i4 = i6;
            arrayList = arrayList;
            str2 = null;
        }
        ArrayList<C3643dV> arrayList2 = arrayList;
        try {
            File file5 = new File(context.getExternalFilesDir(str2), str3);
            file5.mkdirs();
            File file6 = new File(file5, "msa_results.csv");
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file6), SD.a), 8192);
            try {
                bufferedWriter.append((CharSequence) "file,segment,duration_ms,action,p_direct,alpha,p_final,tau_high,engagement,regime,name_score,is_owner,hard_open,scorer,reason,label").append('\n');
                for (C3643dV c3643dV : arrayList2) {
                    ZW zw = c3643dV.c;
                    bufferedWriter.append((CharSequence) AbstractC6552oM.Q(AbstractC6820pM.i(AbstractC5386k03.b(c3643dV.a), String.valueOf(c3643dV.b), String.valueOf(zw.l), zw.d.name(), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.e)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.f)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.g)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.h)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.i)}, 1)), zw.c, String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(zw.k)}, 1)), String.valueOf(zw.j), String.valueOf(zw.m), zw.o, AbstractC5386k03.b(zw.p), ""), ",", null, null, null, 62)).append('\n');
                }
                AbstractC8254uh3.a(bufferedWriter, null);
                arrayList2.size();
                file6.getAbsolutePath();
                file = file6;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC8254uh3.a(bufferedWriter, th3);
                    throw th4;
                }
            }
        } catch (Throwable unused3) {
            file = null;
        }
        listK.size();
        listK.size();
        int size = listK.size();
        if (arrayList2.isEmpty()) {
            i = 0;
        } else {
            Iterator it = arrayList2.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                if (((C3643dV) it.next()).c.d == TW1.FORWARD && (i11 = i11 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            i = i11;
        }
        if (arrayList2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it2 = arrayList2.iterator();
            int i12 = 0;
            while (it2.hasNext()) {
                if (((C3643dV) it2.next()).c.d == TW1.ABSTAIN && (i12 = i12 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            i2 = i12;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (((C3643dV) it3.next()).c.d == TW1.SUPPRESS && (i3 = i3 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        return new C3375cV(size, i5, i, i2, i3, file, null);
    }
}
