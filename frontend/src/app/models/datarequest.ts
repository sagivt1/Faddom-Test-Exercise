/**
 * Represent the data sent to backend server
 */
export interface DataRequest {
    ip: string;
    // Start Time
    start: string;
    // End Time
    end: string;
    interval: number;
}
