package defpackage;

import android.content.Context;
import android.util.SparseArray;
import androidx.security.crypto.MasterKey;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class I03 {
    public static final SparseArray a;
    public static final SparseArray b;
    public static final AtomicReference c;
    public static final HashMap d;

    static {
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        b = sparseArray2;
        c = new AtomicReference();
        sparseArray.put(-1, EnumC3964eg3.FORMAT_UNKNOWN);
        sparseArray.put(1, EnumC3964eg3.FORMAT_CODE_128);
        sparseArray.put(2, EnumC3964eg3.FORMAT_CODE_39);
        sparseArray.put(4, EnumC3964eg3.FORMAT_CODE_93);
        sparseArray.put(8, EnumC3964eg3.FORMAT_CODABAR);
        sparseArray.put(16, EnumC3964eg3.FORMAT_DATA_MATRIX);
        sparseArray.put(32, EnumC3964eg3.FORMAT_EAN_13);
        sparseArray.put(64, EnumC3964eg3.FORMAT_EAN_8);
        sparseArray.put(128, EnumC3964eg3.FORMAT_ITF);
        sparseArray.put(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, EnumC3964eg3.FORMAT_QR_CODE);
        sparseArray.put(512, EnumC3964eg3.FORMAT_UPC_A);
        sparseArray.put(1024, EnumC3964eg3.FORMAT_UPC_E);
        sparseArray.put(2048, EnumC3964eg3.FORMAT_PDF417);
        sparseArray.put(4096, EnumC3964eg3.FORMAT_AZTEC);
        sparseArray2.put(0, EnumC4232fg3.TYPE_UNKNOWN);
        sparseArray2.put(1, EnumC4232fg3.TYPE_CONTACT_INFO);
        sparseArray2.put(2, EnumC4232fg3.TYPE_EMAIL);
        sparseArray2.put(3, EnumC4232fg3.TYPE_ISBN);
        sparseArray2.put(4, EnumC4232fg3.TYPE_PHONE);
        sparseArray2.put(5, EnumC4232fg3.TYPE_PRODUCT);
        sparseArray2.put(6, EnumC4232fg3.TYPE_SMS);
        sparseArray2.put(7, EnumC4232fg3.TYPE_TEXT);
        sparseArray2.put(8, EnumC4232fg3.TYPE_URL);
        sparseArray2.put(9, EnumC4232fg3.TYPE_WIFI);
        sparseArray2.put(10, EnumC4232fg3.TYPE_GEO);
        sparseArray2.put(11, EnumC4232fg3.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, EnumC4232fg3.TYPE_DRIVER_LICENSE);
        HashMap map = new HashMap();
        d = map;
        map.put(1, EnumC7723si3.CODE_128);
        map.put(2, EnumC7723si3.CODE_39);
        map.put(4, EnumC7723si3.CODE_93);
        map.put(8, EnumC7723si3.CODABAR);
        map.put(16, EnumC7723si3.DATA_MATRIX);
        map.put(32, EnumC7723si3.EAN_13);
        map.put(64, EnumC7723si3.EAN_8);
        map.put(128, EnumC7723si3.ITF);
        map.put(Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE), EnumC7723si3.QR_CODE);
        map.put(512, EnumC7723si3.UPC_A);
        map.put(1024, EnumC7723si3.UPC_E);
        map.put(2048, EnumC7723si3.PDF417);
        map.put(4096, EnumC7723si3.AZTEC);
    }

    public static C7991ti3 a(C2137Uo c2137Uo) {
        c2137Uo.getClass();
        C1018Ju c1018Ju = new C1018Ju();
        c1018Ju.c(d.values());
        C1563Pa1 c1563Pa1 = new C1563Pa1(26, false);
        c1563Pa1.P = c1018Ju.e();
        return new C7991ti3(c1563Pa1);
    }

    public static void b(Ei3 ei3, Uf3 uf3) {
        C6339nZ2 c6339nZ2 = new C6339nZ2();
        c6339nZ2.a = uf3;
        ei3.b(c6339nZ2, Vf3.ON_DEVICE_BARCODE_LOAD);
    }

    public static boolean c() {
        AtomicReference atomicReference = c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        Context contextB = C4771hh1.c().b();
        C4063f33 c4063f33 = C5560ke3.h;
        boolean z = C4869i40.a(contextB, ModuleDescriptor.MODULE_ID) > 0;
        atomicReference.set(Boolean.valueOf(z));
        return z;
    }
}
