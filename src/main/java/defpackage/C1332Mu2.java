package defpackage;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Mu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1332Mu2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C1852Ru2 S;
    public final /* synthetic */ C1228Lu2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1332Mu2(C1852Ru2 c1852Ru2, C1228Lu2 c1228Lu2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c1852Ru2;
        this.T = c1228Lu2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1332Mu2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1332Mu2(this.S, this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0183  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:143:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:145:0x0201  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6 A[Catch: all -> 0x0116, TryCatch #2 {all -> 0x0116, blocks: (B:68:0x00e0, B:70:0x00e6, B:77:0x0109, B:73:0x00fa, B:65:0x00d9, B:82:0x011d, B:85:0x0125, B:88:0x012f, B:90:0x0138, B:93:0x013f, B:100:0x016c, B:96:0x015d), top: B:227:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fa A[Catch: all -> 0x0116, TryCatch #2 {all -> 0x0116, blocks: (B:68:0x00e0, B:70:0x00e6, B:77:0x0109, B:73:0x00fa, B:65:0x00d9, B:82:0x011d, B:85:0x0125, B:88:0x012f, B:90:0x0138, B:93:0x013f, B:100:0x016c, B:96:0x015d), top: B:227:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0104  */
    /* JADX WARN: Code duplicated, block: B:76:0x0107 A[PHI: r5
  0x0107: PHI (r5v24 java.lang.String) = (r5v23 java.lang.String), (r5v29 java.lang.String) binds: [B:69:0x00e4, B:74:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Object nu1;
        boolean z;
        Object obj2;
        String str;
        Activity activity;
        EnumC0635Gc0 enumC0635Gc0;
        Object nu2;
        boolean z2;
        Object obj3;
        D42 d42;
        String string;
        String lastPathSegment;
        String type;
        String str2;
        String lowerCase;
        Gg3.i(obj);
        Context context = this.S.a;
        List list = this.T.a;
        ContentResolver contentResolver = context.getContentResolver();
        ArrayList<D42> arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = 1;
                break;
            }
            Uri uri = (Uri) it.next();
            try {
                String scheme = uri.getScheme();
                if (scheme != null) {
                    int iHashCode = scheme.hashCode();
                    if (iHashCode == 3143036) {
                        i = 1;
                        if (scheme.equals("file")) {
                            String path = uri.getPath();
                            if (path != null) {
                                File file = new File(path);
                                if (file.isFile() && file.canRead()) {
                                    String name = file.getName();
                                    String lowerCase2 = AbstractC5868ln2.j0(file.getName(), '.', "").toLowerCase(Locale.ROOT);
                                    String mimeTypeFromExtension = lowerCase2.length() == 0 ? null : MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase2);
                                    nu2 = new D42(uri, name, mimeTypeFromExtension == null ? "application/octet-stream" : mimeTypeFromExtension, file.length());
                                    z2 = nu2 instanceof NU1;
                                    obj3 = nu2;
                                    if (z2) {
                                        obj3 = null;
                                    }
                                    d42 = (D42) obj3;
                                }
                            }
                            d42 = null;
                        } else {
                            nu2 = null;
                            z2 = nu2 instanceof NU1;
                            obj3 = nu2;
                            if (z2) {
                                obj3 = null;
                            }
                            d42 = (D42) obj3;
                        }
                    } else if (iHashCode == 951530617 && scheme.equals("content")) {
                        try {
                            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_display_name", "_size"}, null, null, null);
                            long j = -1;
                            if (cursorQuery != null) {
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        int columnIndex = cursorQuery.getColumnIndex("_display_name");
                                        int columnIndex2 = cursorQuery.getColumnIndex("_size");
                                        string = (columnIndex < 0 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                                        if (columnIndex2 >= 0 && !cursorQuery.isNull(columnIndex2)) {
                                            j = cursorQuery.getLong(columnIndex2);
                                        }
                                    } else {
                                        string = null;
                                    }
                                    AbstractC8254uh3.a(cursorQuery, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        AbstractC8254uh3.a(cursorQuery, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                string = null;
                            }
                            long jG = j < 0 ? AbstractC7301r83.g(contentResolver, uri) : j;
                            if (jG < 0) {
                                d42 = null;
                                i = 1;
                            } else {
                                try {
                                    if (string != null) {
                                        i = 1;
                                        if (!(!AbstractC8011tn2.o(string))) {
                                            string = null;
                                        }
                                        if (string != null) {
                                            lastPathSegment = string;
                                        }
                                        type = contentResolver.getType(uri);
                                        if (type == null) {
                                            lowerCase = AbstractC5868ln2.j0(lastPathSegment, '.', "").toLowerCase(Locale.ROOT);
                                            if (lowerCase.length() == 0) {
                                                type = null;
                                            } else {
                                                type = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                                            }
                                            if (type == null) {
                                                str2 = "application/octet-stream";
                                            } else {
                                                str2 = type;
                                            }
                                        } else {
                                            str2 = type;
                                        }
                                        nu2 = new D42(uri, lastPathSegment, str2, jG);
                                        z2 = nu2 instanceof NU1;
                                        obj3 = nu2;
                                        if (z2) {
                                            obj3 = null;
                                        }
                                        d42 = (D42) obj3;
                                    } else {
                                        i = 1;
                                    }
                                    type = contentResolver.getType(uri);
                                    if (type == null) {
                                        lowerCase = AbstractC5868ln2.j0(lastPathSegment, '.', "").toLowerCase(Locale.ROOT);
                                        if (lowerCase.length() == 0) {
                                            type = null;
                                        } else {
                                            type = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                                        }
                                        if (type == null) {
                                            str2 = "application/octet-stream";
                                        } else {
                                            str2 = type;
                                        }
                                    } else {
                                        str2 = type;
                                    }
                                    nu2 = new D42(uri, lastPathSegment, str2, jG);
                                } catch (Throwable th3) {
                                    th = th3;
                                    nu2 = new NU1(th);
                                }
                                lastPathSegment = uri.getLastPathSegment();
                                if (lastPathSegment == null) {
                                    lastPathSegment = "file";
                                }
                                z2 = nu2 instanceof NU1;
                                obj3 = nu2;
                                if (z2) {
                                    obj3 = null;
                                }
                                d42 = (D42) obj3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            i = 1;
                        }
                    } else {
                        i = 1;
                        nu2 = null;
                        z2 = nu2 instanceof NU1;
                        obj3 = nu2;
                        if (z2) {
                            obj3 = null;
                        }
                        d42 = (D42) obj3;
                    }
                } else {
                    i = 1;
                    nu2 = null;
                    z2 = nu2 instanceof NU1;
                    obj3 = nu2;
                    if (z2) {
                        obj3 = null;
                    }
                    d42 = (D42) obj3;
                }
            } catch (Throwable th5) {
                th = th5;
                i = 1;
            }
            if (d42 == null) {
                arrayList = null;
                break;
            }
            arrayList.add(d42);
        }
        C1228Lu2 c1228Lu2 = this.S.f;
        C1228Lu2 c1228Lu3 = this.T;
        UG2 ug2 = UG2.a;
        if (c1228Lu2 != c1228Lu3) {
            return ug2;
        }
        C6692os2 c6692os2 = C6692os2.b;
        if (arrayList == null) {
            this.S.d(new C2164Uu2(c6692os2, 0));
            return ug2;
        }
        Iterator it2 = arrayList.iterator();
        long j2 = 0;
        while (it2.hasNext()) {
            j2 += ((D42) it2.next()).d;
        }
        LQ1 lq1 = AbstractC0817Hv2.a;
        String strB = this.T.b;
        if (strB == null) {
            try {
                nu1 = Settings.Global.getString(this.S.a.getContentResolver(), "device_name");
            } catch (Throwable th6) {
                nu1 = new NU1(th6);
            }
            z = nu1 instanceof NU1;
            obj2 = nu1;
            if (z) {
                obj2 = null;
            }
            str = (String) obj2;
            LQ1 lq2 = AbstractC0817Hv2.a;
            if (str == null) {
                str = Build.MODEL;
            } else {
                if (((AbstractC8011tn2.o(str) ? 1 : 0) ^ i) == 0) {
                    str = null;
                }
                if (str == null) {
                    str = Build.MODEL;
                }
            }
            strB = AbstractC0817Hv2.b(str);
        } else {
            if (((AbstractC8011tn2.o(strB) ? 1 : 0) ^ i) == 0) {
                strB = null;
            }
            if (strB == null) {
                nu1 = Settings.Global.getString(this.S.a.getContentResolver(), "device_name");
                z = nu1 instanceof NU1;
                obj2 = nu1;
                if (z) {
                    obj2 = null;
                }
                str = (String) obj2;
                LQ1 lq3 = AbstractC0817Hv2.a;
                if (str == null) {
                    str = Build.MODEL;
                } else {
                    if (((AbstractC8011tn2.o(str) ? 1 : 0) ^ i) == 0) {
                        str = null;
                    }
                    if (str == null) {
                        str = Build.MODEL;
                    }
                }
                strB = AbstractC0817Hv2.b(str);
            }
        }
        String strB2 = AbstractC0817Hv2.b(strB);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (D42 d43 : arrayList) {
            Set set = EnumC0635Gc0.P;
            String str3 = d43.c;
            String str4 = d43.b;
            String lowerCase3 = str3 != null ? str3.toLowerCase(Locale.ROOT) : null;
            if (lowerCase3 == null) {
                lowerCase3 = "";
            }
            String lowerCase4 = str4 != null ? AbstractC5868ln2.j0(str4, '.', "").toLowerCase(Locale.ROOT) : null;
            if (lowerCase4 == null) {
                lowerCase4 = "";
            }
            if (lowerCase3.equals("application/vnd.android.package-archive") || lowerCase4.equals("apk")) {
                enumC0635Gc0 = EnumC0635Gc0.APK;
            } else if (AbstractC8011tn2.u(lowerCase3, "image/", false)) {
                enumC0635Gc0 = EnumC0635Gc0.IMAGE;
            } else if (AbstractC8011tn2.u(lowerCase3, "video/", false)) {
                enumC0635Gc0 = EnumC0635Gc0.VIDEO;
            } else if (AbstractC8011tn2.u(lowerCase3, "audio/", false)) {
                enumC0635Gc0 = EnumC0635Gc0.AUDIO;
            } else if (AbstractC8011tn2.u(lowerCase3, "text/", false) || lowerCase3.equals("application/pdf") || AbstractC5868ln2.x(lowerCase3, "document", false) || AbstractC5868ln2.x(lowerCase3, "sheet", false) || AbstractC5868ln2.x(lowerCase3, "presentation", false) || AbstractC5868ln2.x(lowerCase3, "msword", false) || AbstractC5868ln2.x(lowerCase3, "ms-excel", false) || AbstractC5868ln2.x(lowerCase3, "ms-powerpoint", false)) {
                enumC0635Gc0 = EnumC0635Gc0.DOCUMENT;
            } else if (EnumC0635Gc0.P.contains(lowerCase4)) {
                enumC0635Gc0 = EnumC0635Gc0.IMAGE;
            } else if (EnumC0635Gc0.Q.contains(lowerCase4)) {
                enumC0635Gc0 = EnumC0635Gc0.VIDEO;
            } else if (EnumC0635Gc0.R.contains(lowerCase4)) {
                enumC0635Gc0 = EnumC0635Gc0.AUDIO;
            } else {
                enumC0635Gc0 = EnumC0635Gc0.S.contains(lowerCase4) ? EnumC0635Gc0.DOCUMENT : EnumC0635Gc0.OTHER;
            }
            arrayList2.add(enumC0635Gc0);
        }
        Set setT0 = AbstractC6552oM.t0(arrayList2);
        C0584Fp1 c0584Fp1 = new C0584Fp1(strB2, size, j2, setT0);
        if (i > size || size >= 501 || 0 > j2 || j2 >= 68719476737L) {
            this.S.d(new C2164Uu2(c6692os2, 0));
            return ug2;
        }
        byte[] bArr = new byte[8];
        this.S.e.nextBytes(bArr);
        this.T.d = arrayList;
        this.T.e = new C0991Jn0(i, bArr, c0584Fp1);
        this.S.d(new C2476Xu2(c0584Fp1, System.currentTimeMillis()));
        Set set2 = EnumC0635Gc0.P;
        AbstractC9172y73.d("send ready files=" + size + " bytes=" + j2 + " kinds=" + W73.h(setT0));
        WeakReference weakReference = this.S.g;
        if (weakReference != null && (activity = (Activity) weakReference.get()) != null) {
            activity.runOnUiThread(new PO1(7, this.S, activity));
        }
        return ug2;
    }
}
