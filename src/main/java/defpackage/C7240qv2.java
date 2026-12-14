package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.StatFs;
import com.getmaya.android.tapsend.TapShareActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: qv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7240qv2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ TapShareActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7240qv2(InterfaceC4174fU interfaceC4174fU, Context context, TapShareActivity tapShareActivity) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = tapShareActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7240qv2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7240qv2(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        C0193Bv2 c0193Bv2;
        Object nu2;
        Object nu3;
        Object obj2;
        Object nu4;
        String string;
        long j;
        Gg3.i(obj);
        SecureRandom secureRandom = C0713Gv2.a;
        Context context = this.S;
        C0713Gv2.b(3600000L, context);
        TapShareActivity tapShareActivity = this.T;
        List list = tapShareActivity.l0;
        boolean zIsEmpty = list.isEmpty();
        C9383yv2 c9383yv2 = C9383yv2.a;
        if (zIsEmpty) {
            return c9383yv2;
        }
        ContentResolver contentResolver = context.getContentResolver();
        List listL0 = AbstractC6552oM.l0(list, 100);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listL0, 10));
        Iterator it = listL0.iterator();
        while (it.hasNext()) {
            try {
                obj2 = null;
                try {
                    Cursor cursorQuery = contentResolver.query((Uri) it.next(), new String[]{"_display_name", "_size"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                int columnIndex = cursorQuery.getColumnIndex("_display_name");
                                int columnIndex2 = cursorQuery.getColumnIndex("_size");
                                string = (columnIndex < 0 || cursorQuery.isNull(columnIndex)) ? null : cursorQuery.getString(columnIndex);
                                if (columnIndex2 >= 0 && !cursorQuery.isNull(columnIndex2)) {
                                    j = cursorQuery.getLong(columnIndex2);
                                }
                                AbstractC8254uh3.a(cursorQuery, null);
                            } else {
                                string = null;
                            }
                            j = -1;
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
                        j = -1;
                    }
                    nu4 = new C5911ly1(string, Long.valueOf(j));
                } catch (Throwable th3) {
                    th = th3;
                    nu4 = new NU1(th);
                }
            } catch (Throwable th4) {
                th = th4;
                obj2 = null;
            }
            Object c5911ly1 = new C5911ly1(obj2, -1L);
            if (nu4 instanceof NU1) {
                nu4 = c5911ly1;
            }
            arrayList.add((C5911ly1) nu4);
        }
        Iterator it2 = arrayList.iterator();
        long jC = 0;
        while (it2.hasNext()) {
            jC += AbstractC9316yf3.c(((Number) ((C5911ly1) it2.next()).P).longValue(), 0L);
        }
        try {
            nu1 = Long.valueOf(new StatFs(context.getCacheDir().getPath()).getAvailableBytes());
        } catch (Throwable th5) {
            nu1 = new NU1(th5);
        }
        if (nu1 instanceof NU1) {
            nu1 = Long.MAX_VALUE;
        }
        if (jC + 209715200 > ((Number) nu1).longValue()) {
            return new C9651zv2(jC);
        }
        File file = new File(context.getCacheDir(), "tapsend_share");
        byte[] bArr = new byte[6];
        C0713Gv2.a.nextBytes(bArr);
        File file2 = new File(file, AbstractC0450Ei.D(bArr, "", null, null, C2248Vp2.W, 30));
        boolean zMkdirs = file2.mkdirs();
        C0193Bv2 c0193Bv3 = C0193Bv2.a;
        if (!zMkdirs) {
            return c0193Bv3;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList(listL0.size());
        ArrayList arrayList3 = new ArrayList(listL0.size());
        byte[] bArr2 = new byte[65536];
        try {
            Iterator it3 = listL0.iterator();
            int i = 0;
            while (true) {
                if (!it3.hasNext()) {
                    List list2 = list;
                    AbstractC9172y73.d("share copied files=" + arrayList2.size() + " skipped=" + (list2.size() - listL0.size()));
                    return new C0089Av2(file2, arrayList2, arrayList3, list2.size() - listL0.size());
                }
                Object next = it3.next();
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                Uri uri = (Uri) next;
                LQ1 lq1 = AbstractC0817Hv2.a;
                String lastPathSegment = (String) ((C5911ly1) arrayList.get(i)).O;
                if (lastPathSegment == null) {
                    lastPathSegment = uri.getLastPathSegment();
                }
                String strI = AbstractC0817Hv2.i(AbstractC0817Hv2.c(lastPathSegment), hashSet);
                c0193Bv2 = c0193Bv3;
                try {
                    hashSet.add(strI.toLowerCase(Locale.ROOT));
                    File file3 = new File(file2, strI);
                    ArrayList arrayList4 = arrayList;
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    try {
                        if (inputStreamOpenInputStream == null) {
                            AbstractC3946ed0.h(file2);
                            break;
                        }
                        HashSet hashSet2 = hashSet;
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file3);
                            while (true) {
                                long j2 = 0;
                                while (true) {
                                    try {
                                        if (Boolean.valueOf(tapShareActivity.j0.get()).booleanValue()) {
                                            try {
                                                AbstractC3946ed0.h(file2);
                                            } catch (Throwable unused) {
                                            }
                                            AbstractC8254uh3.a(fileOutputStream, null);
                                            AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                                            return c9383yv2;
                                        }
                                        int i3 = inputStreamOpenInputStream.read(bArr2);
                                        if (i3 >= 0) {
                                            TapShareActivity tapShareActivity2 = tapShareActivity;
                                            fileOutputStream.write(bArr2, 0, i3);
                                            List list3 = list;
                                            j2 += (long) i3;
                                            if (j2 >= 16777216) {
                                                try {
                                                    nu3 = Long.valueOf(new StatFs(context.getCacheDir().getPath()).getAvailableBytes());
                                                } catch (Throwable th6) {
                                                    nu3 = new NU1(th6);
                                                }
                                                if (nu3 instanceof NU1) {
                                                    nu3 = Long.MAX_VALUE;
                                                }
                                                if (((Number) nu3).longValue() < 209715200) {
                                                    C9651zv2 c9651zv2 = new C9651zv2(jC);
                                                    try {
                                                        AbstractC3946ed0.h(file2);
                                                    } catch (Throwable unused2) {
                                                    }
                                                    AbstractC8254uh3.a(fileOutputStream, null);
                                                    AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                                                    return c9651zv2;
                                                }
                                                list = list3;
                                                tapShareActivity = tapShareActivity2;
                                            } else {
                                                list = list3;
                                                tapShareActivity = tapShareActivity2;
                                            }
                                        }
                                        e = e;
                                        String str = C0016Ad1.e;
                                        Object c9651zv3 = Z03.g(e) ? new C9651zv2(jC) : c0193Bv2;
                                        try {
                                            AbstractC3946ed0.h(file2);
                                            return c9651zv3;
                                        } catch (Throwable unused3) {
                                            return c9651zv3;
                                        }
                                    } catch (Throwable th7) {
                                        try {
                                            throw th7;
                                        } catch (Throwable th8) {
                                            AbstractC8254uh3.a(fileOutputStream, th7);
                                            throw th8;
                                        }
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th9) {
                                        AbstractC8254uh3.a(inputStreamOpenInputStream, th);
                                        throw th9;
                                    }
                                }
                            }
                            TapShareActivity tapShareActivity3 = tapShareActivity;
                            List list4 = list;
                            AbstractC8254uh3.a(fileOutputStream, null);
                            AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                            if (file3.length() <= 0) {
                                AbstractC3946ed0.h(file2);
                                break;
                            }
                            arrayList2.add(Uri.fromFile(file3));
                            try {
                                nu2 = contentResolver.getType(uri);
                            } catch (Throwable th10) {
                                nu2 = new NU1(th10);
                            }
                            if (nu2 instanceof NU1) {
                                nu2 = null;
                            }
                            arrayList3.add(nu2);
                            c0193Bv3 = c0193Bv2;
                            i = i2;
                            list = list4;
                            arrayList = arrayList4;
                            hashSet = hashSet2;
                            tapShareActivity = tapShareActivity3;
                        } catch (Throwable th11) {
                            throw th11;
                        }
                    } catch (Throwable unused4) {
                    }
                } catch (Exception e) {
                    e = e;
                }
            }
            return c0193Bv2;
        } catch (Exception e2) {
            e = e2;
            c0193Bv2 = c0193Bv3;
        }
    }
}
