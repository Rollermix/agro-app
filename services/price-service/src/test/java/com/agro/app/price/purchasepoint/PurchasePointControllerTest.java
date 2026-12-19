package com.agro.app.price.purchasepoint;

import com.agro.app.price.purchasepoint.dto.PurchasePointRequest;
import com.agro.app.price.purchasepoint.exception.NotPurchasePointMemberException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class PurchasePointControllerTest {

    private static final Long PURCHASE_POINT_ID = 1l;
    private static final UUID USER_ID = UUID.randomUUID();

    @Mock
    private PurchasePointRepository purchasePointRepository;
    @Mock
    private PurchasePointMemberRepository purchasePointMemberRepository;
    @InjectMocks
    private PurchasePointService purchasePointService;

    @Test
    void strangerIsRejected(){
        when(purchasePointMemberRepository.existsByPurchasePointIdAndUserId(PURCHASE_POINT_ID, USER_ID)).thenReturn(false);
        assertThatThrownBy(() -> purchasePointService.requireMember(PURCHASE_POINT_ID,USER_ID))
                .isInstanceOf(NotPurchasePointMemberException.class);
    }

    @Test
    void memberIsAccepted(){
        when(purchasePointMemberRepository.existsByPurchasePointIdAndUserId(PURCHASE_POINT_ID, USER_ID)).thenReturn(true);
        assertThatCode( () -> purchasePointService.requireMember(PURCHASE_POINT_ID, USER_ID))
                .doesNotThrowAnyException();
    }

    @Test
    void createrBecomesMember(){
        PurchasePoint saved = mock(PurchasePoint.class);
        when(saved.getPurchasePointId()).thenReturn(PURCHASE_POINT_ID);
        when((purchasePointRepository.save(any()))).thenReturn(saved);

        PurchasePointRequest request = new PurchasePointRequest("Test data", "Radom", null,null,
                Voivodeship.DOLNOSLASKIE, null, null, null, null,null,null,
                null, null);
        purchasePointService.createPurchasePoint(request,USER_ID);
        ArgumentCaptor<PurchasePointMember> captor = ArgumentCaptor.forClass(PurchasePointMember.class);
        verify(purchasePointMemberRepository).save(captor.capture());
        assertThat(captor.getValue().getPurchasePointId()).isEqualTo(PURCHASE_POINT_ID);
        assertThat(captor.getValue().getUserId()).isEqualTo(USER_ID);
    }
}