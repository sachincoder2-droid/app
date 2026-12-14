package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class U9 implements InterfaceC6268nI {
    public final ClipboardManager a;

    public U9(Context context) {
        this.a = (ClipboardManager) context.getSystemService("clipboard");
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0100  */
    public final C0950Jd a() {
        boolean z;
        byte b = 2;
        ClipData primaryClip = this.a.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        boolean z2 = false;
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        CharSequence text = itemAt != null ? itemAt.getText() : null;
        if (text == null) {
            return null;
        }
        if (!(text instanceof Spanned)) {
            return new C0950Jd(6, text.toString(), null);
        }
        Spanned spanned = (Spanned) text;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, text.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int length = annotationArr.length - 1;
        byte b2 = 4;
        if (length >= 0) {
            int i = 0;
            while (true) {
                Annotation annotation = annotationArr[i];
                if (AbstractC2894ag3.b(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    int spanStart = spanned.getSpanStart(annotation);
                    int spanEnd = spanned.getSpanEnd(annotation);
                    LW1 lw1 = new LW1(annotation.getValue());
                    long j = C8427vM.h;
                    long j2 = j;
                    long jZ = C3298cB2.c;
                    long jZ2 = jZ;
                    C1794Rg0 c1794Rg0 = null;
                    C1378Ng0 c1378Ng0 = null;
                    C1482Og0 c1482Og0 = null;
                    String string = null;
                    C5873lp c5873lp = null;
                    C7846tA2 c7846tA2 = null;
                    C0521Ez2 c0521Ez2 = null;
                    B92 b92 = null;
                    while (true) {
                        Parcel parcel = (Parcel) lw1.P;
                        if (parcel.dataAvail() > 1) {
                            byte b3 = parcel.readByte();
                            if (b3 == 1) {
                                if (parcel.dataAvail() >= 8) {
                                    j = parcel.readLong();
                                    int i2 = C8427vM.i;
                                }
                            } else if (b3 != b) {
                                int i3 = 3;
                                if (b3 == 3) {
                                    if (parcel.dataAvail() >= b2) {
                                        c1794Rg0 = new C1794Rg0(parcel.readInt());
                                        b = 2;
                                    }
                                } else if (b3 == b2) {
                                    if (parcel.dataAvail() >= 1) {
                                        byte b4 = parcel.readByte();
                                        c1378Ng0 = new C1378Ng0((b4 != 0 && b4 == 1) ? 1 : 0);
                                        b = 2;
                                    }
                                } else if (b3 == 5) {
                                    if (parcel.dataAvail() >= 1) {
                                        byte b5 = parcel.readByte();
                                        if (b5 == 0) {
                                            i3 = 0;
                                        } else if (b5 == 1) {
                                            i3 = 1;
                                        } else if (b5 != 3) {
                                            if (b5 == 2) {
                                                i3 = 2;
                                            } else {
                                                i3 = 0;
                                            }
                                        }
                                        c1482Og0 = new C1482Og0(i3);
                                        b = 2;
                                    }
                                } else if (b3 == 6) {
                                    string = parcel.readString();
                                    b = 2;
                                } else if (b3 == 7) {
                                    if (parcel.dataAvail() >= 5) {
                                        jZ2 = lw1.z();
                                        b = 2;
                                    }
                                } else if (b3 == 8) {
                                    if (parcel.dataAvail() >= b2) {
                                        c5873lp = new C5873lp(parcel.readFloat());
                                        b = 2;
                                    }
                                } else if (b3 == 9) {
                                    if (parcel.dataAvail() >= 8) {
                                        c7846tA2 = new C7846tA2(parcel.readFloat(), parcel.readFloat());
                                        b = 2;
                                    }
                                } else if (b3 != 10) {
                                    if (b3 != 11) {
                                        z = false;
                                        if (b3 == 12) {
                                            if (parcel.dataAvail() < 20) {
                                                break;
                                            }
                                            long j3 = parcel.readLong();
                                            int i4 = C8427vM.i;
                                            b92 = new B92(parcel.readFloat(), j3, R73.a(parcel.readFloat(), parcel.readFloat()));
                                        }
                                    } else if (parcel.dataAvail() >= b2) {
                                        int i5 = parcel.readInt();
                                        boolean z3 = (i5 & 2) != 0;
                                        boolean z4 = (i5 & 1) != 0;
                                        C0521Ez2 c0521Ez3 = C0521Ez2.d;
                                        C0521Ez2 c0521Ez4 = C0521Ez2.c;
                                        if (z3 && z4) {
                                            List listI = AbstractC6820pM.i(c0521Ez3, c0521Ez4);
                                            z = false;
                                            Integer numValueOf = 0;
                                            int size = listI.size();
                                            for (int i6 = 0; i6 < size; i6++) {
                                                numValueOf = Integer.valueOf(numValueOf.intValue() | ((C0521Ez2) listI.get(i6)).a);
                                            }
                                            c0521Ez2 = new C0521Ez2(numValueOf.intValue());
                                        } else {
                                            z = false;
                                            c0521Ez2 = z3 ? c0521Ez3 : z4 ? c0521Ez4 : C0521Ez2.b;
                                        }
                                    }
                                    b = 2;
                                    b2 = 4;
                                } else if (parcel.dataAvail() >= 8) {
                                    j2 = parcel.readLong();
                                    int i7 = C8427vM.i;
                                    b = 2;
                                }
                            } else if (parcel.dataAvail() >= 5) {
                                jZ = lw1.z();
                            }
                        }
                        z = false;
                        break;
                    }
                    arrayList.add(new C0846Id(new C7192qj2(j, jZ, c1794Rg0, c1378Ng0, c1482Og0, null, string, jZ2, c5873lp, c7846tA2, null, j2, c0521Ez2, b92, 49152), spanStart, spanEnd));
                } else {
                    z = z2;
                }
                if (i == length) {
                    break;
                }
                i++;
                z2 = z;
                b = 2;
                b2 = 4;
            }
        }
        return new C0950Jd(4, text.toString(), arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    public final void b(C0950Jd c0950Jd) {
        boolean zIsEmpty = c0950Jd.b().isEmpty();
        CharSequence charSequence = c0950Jd.O;
        if (!zIsEmpty) {
            SpannableString spannableString = new SpannableString(charSequence);
            LS1 ls1 = new LS1();
            ls1.O = Parcel.obtain();
            List listB = c0950Jd.b();
            int size = listB.size();
            for (int i = 0; i < size; i++) {
                C0846Id c0846Id = (C0846Id) listB.get(i);
                C7192qj2 c7192qj2 = (C7192qj2) c0846Id.a;
                ((Parcel) ls1.O).recycle();
                ls1.O = Parcel.obtain();
                long jA = c7192qj2.a.a();
                long j = C8427vM.h;
                if (!C8427vM.c(jA, j)) {
                    ls1.e((byte) 1);
                    ((Parcel) ls1.O).writeLong(c7192qj2.a.a());
                }
                long j2 = C3298cB2.c;
                long j3 = c7192qj2.b;
                byte b = 2;
                if (!C3298cB2.a(j3, j2)) {
                    ls1.e((byte) 2);
                    ls1.g(j3);
                }
                C1794Rg0 c1794Rg0 = c7192qj2.c;
                if (c1794Rg0 != null) {
                    ls1.e((byte) 3);
                    ((Parcel) ls1.O).writeInt(c1794Rg0.O);
                }
                C1378Ng0 c1378Ng0 = c7192qj2.d;
                if (c1378Ng0 != null) {
                    ls1.e((byte) 4);
                    int i2 = c1378Ng0.a;
                    ls1.e((!C1378Ng0.a(i2, 0) && C1378Ng0.a(i2, 1)) ? (byte) 1 : (byte) 0);
                }
                C1482Og0 c1482Og0 = c7192qj2.e;
                if (c1482Og0 != null) {
                    ls1.e((byte) 5);
                    int i3 = c1482Og0.a;
                    if (C1482Og0.a(i3, 0)) {
                        b = 0;
                    } else if (C1482Og0.a(i3, 1)) {
                        b = 1;
                    } else if (!C1482Og0.a(i3, 2)) {
                        if (C1482Og0.a(i3, 3)) {
                            b = 3;
                        } else {
                            b = 0;
                        }
                    }
                    ls1.e(b);
                }
                String str = c7192qj2.g;
                if (str != null) {
                    ls1.e((byte) 6);
                    ((Parcel) ls1.O).writeString(str);
                }
                long j4 = c7192qj2.h;
                if (!C3298cB2.a(j4, j2)) {
                    ls1.e((byte) 7);
                    ls1.g(j4);
                }
                C5873lp c5873lp = c7192qj2.i;
                if (c5873lp != null) {
                    ls1.e((byte) 8);
                    ls1.f(c5873lp.a);
                }
                C7846tA2 c7846tA2 = c7192qj2.j;
                if (c7846tA2 != null) {
                    ls1.e((byte) 9);
                    ls1.f(c7846tA2.a);
                    ls1.f(c7846tA2.b);
                }
                long j5 = c7192qj2.l;
                if (!C8427vM.c(j5, j)) {
                    ls1.e((byte) 10);
                    ((Parcel) ls1.O).writeLong(j5);
                }
                C0521Ez2 c0521Ez2 = c7192qj2.m;
                if (c0521Ez2 != null) {
                    ls1.e((byte) 11);
                    ((Parcel) ls1.O).writeInt(c0521Ez2.a);
                }
                B92 b92 = c7192qj2.n;
                if (b92 != null) {
                    ls1.e((byte) 12);
                    ((Parcel) ls1.O).writeLong(b92.a);
                    long j6 = b92.b;
                    ls1.f(C1935Sp1.e(j6));
                    ls1.f(C1935Sp1.f(j6));
                    ls1.f(b92.c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) ls1.O).marshall(), 0)), c0846Id.b, c0846Id.c, 33);
            }
            charSequence = spannableString;
        }
        this.a.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
