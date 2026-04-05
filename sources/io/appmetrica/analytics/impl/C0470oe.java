package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0470oe implements InterfaceC0132b8 {
    public final C0569se a;
    public final C0333j3 b;
    public final C0565sa c;
    public final Jf d;

    public C0470oe() {
        this(new C0569se(), new C0333j3(), new C0565sa(100), new Jf());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Di> fromModel(C0445ne c0445ne) {
        Di diFromModel;
        C0613u8 c0613u8 = new C0613u8();
        c0613u8.a = c0445ne.a;
        c0613u8.f = new C0338j8();
        C0495pe c0495pe = c0445ne.b;
        C0287h8 c0287h8 = new C0287h8();
        c0287h8.a = StringUtils.getUTF8Bytes(c0495pe.a);
        Mn mnA = this.c.a(c0495pe.b);
        c0287h8.b = StringUtils.getUTF8Bytes((String) mnA.a);
        c0287h8.e = c0495pe.c.size();
        Map<String, String> map = c0495pe.d;
        if (map != null) {
            diFromModel = this.a.fromModel(map);
            c0287h8.c = (C0389l8) diFromModel.a;
        } else {
            diFromModel = null;
        }
        c0613u8.f.a = c0287h8;
        C0101a3 c0101a3 = new C0101a3(C0101a3.b(mnA, diFromModel));
        List list = c0495pe.c;
        ArrayList arrayList = new ArrayList();
        this.d.getClass();
        int iComputeInt32Size = c0613u8.a != new C0613u8().a ? CodedOutputByteBufferNano.computeInt32Size(1, c0613u8.a) : 0;
        C0588t8 c0588t8 = c0613u8.b;
        if (c0588t8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(2, c0588t8);
        }
        C0538r8 c0538r8 = c0613u8.c;
        if (c0538r8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, c0538r8);
        }
        C0563s8 c0563s8 = c0613u8.d;
        int i = 4;
        if (c0563s8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(4, c0563s8);
        }
        C0184d8 c0184d8 = c0613u8.e;
        if (c0184d8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(5, c0184d8);
        }
        C0338j8 c0338j8 = c0613u8.f;
        if (c0338j8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(6, c0338j8);
        }
        ArrayList arrayList2 = new ArrayList();
        C0613u8 c0613u82 = new C0613u8();
        c0613u82.a = c0613u8.a;
        C0338j8 c0338j82 = new C0338j8();
        c0613u82.f = c0338j82;
        c0338j82.a = new C0287h8();
        C0287h8 c0287h82 = c0613u82.f.a;
        C0287h8 c0287h83 = c0613u8.f.a;
        c0287h82.b = c0287h83.b;
        c0287h82.a = c0287h83.a;
        c0287h82.e = c0287h83.e;
        c0287h82.c = c0287h83.c;
        int i2 = 0;
        C0101a3 c0101a32 = c0101a3;
        int i3 = iComputeInt32Size;
        while (i2 < list.size()) {
            C0359k3 c0359k3 = (C0359k3) list.get(i2);
            C0313i8 c0313i8 = new C0313i8();
            c0313i8.a = i2;
            Di diFromModel2 = this.b.fromModel(c0359k3);
            c0313i8.b = (C0209e8) diFromModel2.a;
            diFromModel2.b.getBytesTruncated();
            Di di = new Di(c0313i8, diFromModel2);
            Jf jf = this.d;
            C0313i8 c0313i82 = (C0313i8) di.a;
            jf.getClass();
            int iComputeTagSize = CodedOutputByteBufferNano.computeTagSize(i);
            int iComputeMessageSizeNoTag = CodedOutputByteBufferNano.computeMessageSizeNoTag(c0313i82);
            int iComputeRawVarint32Size = iComputeTagSize + iComputeMessageSizeNoTag + ((iComputeMessageSizeNoTag & (-128)) == 0 ? 0 : CodedOutputByteBufferNano.computeRawVarint32Size(iComputeMessageSizeNoTag));
            if (arrayList2.size() != 0 && i3 + iComputeRawVarint32Size > 204800) {
                c0613u82.f.a.d = (C0313i8[]) arrayList2.toArray(new C0313i8[arrayList2.size()]);
                ArrayList arrayList3 = new ArrayList();
                arrayList.add(new Di(c0613u82, c0101a32));
                C0613u8 c0613u83 = new C0613u8();
                c0613u83.a = c0613u8.a;
                C0338j8 c0338j83 = new C0338j8();
                c0613u83.f = c0338j83;
                c0338j83.a = new C0287h8();
                C0287h8 c0287h84 = c0613u83.f.a;
                C0287h8 c0287h85 = c0613u8.f.a;
                c0287h84.b = c0287h85.b;
                c0287h84.a = c0287h85.a;
                c0287h84.e = c0287h85.e;
                c0287h84.c = c0287h85.c;
                c0101a32 = c0101a3;
                i3 = iComputeInt32Size;
                c0613u82 = c0613u83;
                arrayList2 = arrayList3;
            }
            arrayList2.add((C0313i8) di.a);
            c0101a32 = new C0101a3(C0101a3.b(c0101a32, di.b));
            i3 += iComputeRawVarint32Size;
            i2++;
            i = 4;
        }
        c0613u82.f.a.d = (C0313i8[]) arrayList2.toArray(new C0313i8[arrayList2.size()]);
        arrayList.add(new Di(c0613u82, c0101a32));
        return arrayList;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public C0470oe(C0569se c0569se, C0333j3 c0333j3, C0565sa c0565sa, Jf jf) {
        this.a = c0569se;
        this.b = c0333j3;
        this.c = c0565sa;
        this.d = jf;
    }

    public final C0445ne a(List<Di> list) {
        throw new UnsupportedOperationException();
    }
}
