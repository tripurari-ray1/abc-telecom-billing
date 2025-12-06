import { useState, useEffect } from 'react';
import { invoiceService } from '../services/api';

/**
 * Custom hook for invoice data fetching.
 */
export const useInvoices = () => {
  const [invoices, setInvoices] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const fetchInvoices = async () => {
      try {
        setLoading(true);
        // Fetch invoices - adjust endpoint based on your API
        const response = await invoiceService.getOverdue();
        setInvoices(response.data || []);
      } catch (err: any) {
        setError(err.response?.data?.message || 'Failed to fetch invoices');
      } finally {
        setLoading(false);
      }
    };

    fetchInvoices();
  }, []);

  return { invoices, loading, error };
};
